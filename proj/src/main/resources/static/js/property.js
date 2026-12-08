const id = new URLSearchParams(location.search).get('id');
const byId = x => document.getElementById(x);
const UTILITIES = ['CENTRALA_PROPRIE','GAZ','TERMOPANE','AER_CONDITIONAT','LIFT','PARCARE','BALCON','INTERNET_FIBRA','CANALIZARE','CURENT','APA_RETEA'];
let prop;

async function load() {
    const res = await fetch(`/elements/${id}`);
    prop = await res.json();
    byId('title').textContent = `${prop.type}: ${prop.address} (${prop.price} €)`;

    ['address','price','areaSqm','rooms','yearBuilt','contact','floor','buildingFloors','monthlyMaintenance','landAreaSqm','numberOfFloors']
        .forEach(k => { if (byId(k)) byId(k).value = prop[k] ?? ''; });

    byId('aptFields').classList.toggle('d-none', prop.type !== 'APARTMENT');
    byId('houseFields').classList.toggle('d-none', prop.type !== 'HOUSE');
    document.querySelectorAll('input[name="util"]').forEach(c => c.checked = (prop.utilities || []).includes(c.value));

    const items = prop.items || [];
    byId('images').innerHTML = items.filter(i => i.type === 'IMAGE')
        .map(i => `<img src="${i.url}" width="100" height="80" style="object-fit:cover">`).join('');
    byId('notes').innerHTML = items.filter(i => i.type === 'NOTE')
        .map(n => `<li>${n.text} <a href="#" onclick="delNote(${n.id})">[x]</a></li>`).join('');
}

async function delNote(noteId) {
    await fetch(`/elements/${noteId}`, { method: 'DELETE' });
    load();
}

document.addEventListener('DOMContentLoaded', () => {
    byId('utilitiesBox').innerHTML = UTILITIES.map(u => `<label class="me-2"><input type="checkbox" name="util" value="${u}"> ${u}</label>`).join('');
    byId('editForm').onsubmit = async e => {
        e.preventDefault();
        const num = x => byId(x).value ? Number(byId(x).value) : null;
        const body = {
            type: prop.type, address: byId('address').value, price: num('price'),
            areaSqm: num('areaSqm'), rooms: num('rooms'), yearBuilt: num('yearBuilt'),
            contact: byId('contact').value,
            utilities: [...document.querySelectorAll('input[name="util"]:checked')].map(c => c.value),
            floor: num('floor'), buildingFloors: num('buildingFloors'), monthlyMaintenance: num('monthlyMaintenance'),
            landAreaSqm: num('landAreaSqm'), numberOfFloors: num('numberOfFloors')
        };
        await fetch(`/elements/${id}`, { method: 'PUT', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(body) });
        load();
    };

    byId('imgForm').onsubmit = async e => {
        e.preventDefault();
        for (const f of byId('files').files) {
            const fd = new FormData();
            fd.append('file', f);
            await fetch(`/elements/${id}/images`, { method: 'POST', body: fd });
        }
        e.target.reset();
        load();
    };

    byId('noteForm').onsubmit = async e => {
        e.preventDefault();
        await fetch(`/elements/${id}/children`, {
            method: 'POST', headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ type: 'NOTE', text: byId('noteText').value })
        });
        e.target.reset();
        load();
    };

    load();
});