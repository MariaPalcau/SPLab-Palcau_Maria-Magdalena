package com.example.proj.commands;

import com.example.proj.model.Statistics;

public class GetStatisticsCommand implements Command{
    private final CommandContext context;
    private final Long elementId;
    private Statistics statistics;

    public GetStatisticsCommand(CommandContext context) {
        this.context = context;
        elementId = null;
    }

    public GetStatisticsCommand(CommandContext context, Long elementId) {
        this.context = context;
        this.elementId = elementId;
    }

    @Override
    public void execute() {
        this.statistics = (elementId == null)
                ? context.getElementsService().getGlobalStatistics()
                : context.getElementsService().getStatistics(elementId);
    }

    public Statistics getStatistics(){
        return statistics;
    }
}
