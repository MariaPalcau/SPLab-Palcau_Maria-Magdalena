const byId = id => document.getElementById(id);

const UTILITIES = [
    'CENTRALA_PROPRIE', 'GAZ', 'TERMOPANE', 'AER_CONDITIONAT', 'LIFT',
    'PARCARE', 'BALCON', 'INTERNET_FIBRA', 'CANALIZARE', 'CURENT', 'APA_RETEA'
];

const escAttr = str => String(str ?? '').replace(/\\/g, '\\\\').replace(/'/g, "\\'").replace(/"/g, '&quot;');

async function fetchJsonSafe(url, options) {
    const res = await fetch(url, options);
    const text = await res.text();
    if (!res.ok) {
        throw new Error(`HTTP ${res.status}: ${text || res.statusText}`);
    }
    return text ? JSON.parse(text) : null;
}

async function loadElements() {
    try {
        const roots = (await fetchJsonSafe('/elements')) || [];
        byId('elements').innerHTML = roots.length
            ? roots.map(renderNode).join('')
            : '<p class="text-muted">Nicio zonă. Apasă "Adaugă Zonă".</p>';
    } catch (err) {
        byId('elements').innerHTML = `<p class="text-danger small">Eroare la încărcare: ${err.message}</p>`;
    }
}

function renderNode(el) {
    if (el.type === 'ZONE') {
        const children = (el.elements || []).map(renderNode).join('');
        const safeName = escAttr(el.name);
        return `
            <div class="border-start border-3 ps-3 mb-3">
                <div class="d-flex justify-content-between align-items-center bg-light p-2">
                    <div>
                        <strong>${el.name}</strong>
                        <small class="text-muted">${el.description || ''}</small>
                    </div>
                    <div>
                        <button class="btn btn-outline-primary btn-sm" onclick="addZone(${el.id})">Sub-zonă</button>
                        <button class="btn btn-outline-success btn-sm" onclick="openPropForm(${el.id}, '${safeName}')">Proprietate</button>
                        <button class="btn btn-outline-secondary btn-sm" onclick="loadStats(${el.id}, '${safeName}')">Stats</button>
                        <button class="btn btn-outline-danger btn-sm" onclick="del(${el.id})">X</button>
                    </div>
                </div>
                <div class="mt-2">${children}</div>
            </div>`;
    }

    if (el.type === 'APARTMENT' || el.type === 'HOUSE') {
        return `
            <div class="border p-2 mb-2 d-flex justify-content-between align-items-center">
                <div>
                    <span class="badge bg-dark">${el.type}</span>
                    <strong>${el.address}</strong> - ${el.price ?? 0} € (${el.rooms ?? 0} cam, ${el.areaSqm ?? 0} mp)
                </div>
                <div>
                    <a href="property.html?id=${el.id}" class="btn btn-sm btn-link">Detalii</a>
                    <button class="btn btn-sm btn-outline-danger" onclick="del(${el.id})">X</button>
                </div>
            </div>`;
    }
    return '';
}

async function addZone(parentId) {
    const name = prompt('Numele zonei:');
    if (!name || !name.trim()) return;
    const description = prompt('Descriere (opțional):') || '';
    const url = parentId ? `/elements/${parentId}/children` : '/elements';
    try {
        await fetchJsonSafe(url, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ type: 'ZONE', name: name.trim(), description: description.trim() })
        });
        await loadElements();
    } catch (err) {
        alert(`Nu s-a putut adăuga zona: ${err.message}`);
    }
}

function openPropForm(zoneId, zoneName) {
    byId('propForm').reset();
    byId('parentZoneId').value = zoneId;
    byId('propFormTitle').textContent = `Proprietate nouă în: ${zoneName}`;
    byId('propFormBox').classList.remove('d-none');
    toggleType();
}

function closePropForm() {
    byId('propFormBox').classList.add('d-none');
}

function toggleType() {
    const isHouse = byId('type').value === 'HOUSE';
    byId('aptFields').classList.toggle('d-none', isHouse);
    byId('houseFields').classList.toggle('d-none', !isHouse);
}

async function saveProperty(e) {
    e.preventDefault();
    const zoneId = byId('parentZoneId').value;
    const type = byId('type').value;
    const num = id => byId(id).value !== '' ? Number(byId(id).value) : null;
    const payload = {
        type,
        address: byId('address').value,
        price: num('price'),
        areaSqm: num('areaSqm'),
        rooms: num('rooms'),
        yearBuilt: num('yearBuilt'),
        contact: byId('contact').value,
        utilities: [...document.querySelectorAll('input[name="util"]:checked')].map(c => c.value)
    };
    if (type === 'APARTMENT') {
        payload.floor = num('floor');
        payload.buildingFloors = num('buildingFloors');
        payload.monthlyMaintenance = num('monthlyMaintenance');
    } else {
        payload.landAreaSqm = num('landAreaSqm');
        payload.numberOfFloors = num('numberOfFloors');
    }
    try {
        await fetchJsonSafe(`/elements/${zoneId}/children`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        closePropForm();
        await loadElements();
        await loadStats();
    } catch (err) {
        alert(`Eroare la salvarea proprietății: ${err.message}`);
    }
}

async function del(id) {
    if (!confirm('Ștergi elementul?')) return;
    try {
        await fetchJsonSafe(`/elements/${id}`, { method: 'DELETE' });
        await loadElements();
        await loadStats();
    } catch (err) {
        alert(`Eroare la ștergere: ${err.message}`);
    }
}

async function loadStats(id = null, label = 'Global') {
    const url = id ? `/elements/${id}/stats` : '/elements/stats';
    byId('statsTitle').textContent = `Statistici: ${label}`;
    const body = byId('statsBody');
    try {
        const s = await fetchJsonSafe(url);
        if (!s) {
            body.innerHTML = `<span class="text-danger small">Serverul a returnat un răspuns gol pentru ${url}.</span>`;
            return;
        }
        body.innerHTML = `
            <ul class="list-unstyled mb-0 small">
                <li>Proprietăți: <b>${s.properties ?? 0}</b> (${s.apartments ?? 0} ap / ${s.houses ?? 0} case)</li>
                <li>Preț min / max: <b>${Math.round(s.minPrice ?? 0)} € / ${Math.round(s.maxPrice ?? 0)} €</b></li>
                <li>Preț mediu: <b>${Math.round(s.avgPrice ?? 0)} €</b> (${Math.round(s.avgPricePerSqm ?? 0)} €/mp)</li>
                <li>Suprafață medie: <b>${Math.round(s.avgArea ?? 0)} mp</b></li>
                <li>Întreținere medie: <b>${Math.round(s.avgMaintenance ?? 0)} €</b></li>
                <li>Teren mediu: <b>${Math.round(s.avgLandArea ?? 0)} mp</b></li>
            </ul>`;
    } catch (err) {
        body.innerHTML = `<span class="text-danger small">Eroare statistici: ${err.message}</span>`;
    }
}

document.addEventListener('DOMContentLoaded', () => {
    byId('utilitiesBox').innerHTML = UTILITIES.map(u =>
        `<label class="me-2"><input type="checkbox" name="util" value="${u}"> ${u}</label>`
    ).join('');
    byId('propForm').addEventListener('submit', saveProperty);
    loadElements();
    loadStats();
});