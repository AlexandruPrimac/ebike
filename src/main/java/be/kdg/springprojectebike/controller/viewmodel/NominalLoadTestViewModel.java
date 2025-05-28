package be.kdg.springprojectebike.controller.viewmodel;

import be.kdg.springprojectebike.domain.report.NominalLoadTest;
import be.kdg.springprojectebike.domain.report.base.TestBase;

public record NominalLoadTestViewModel(
        Long id,
        Double continuousLoadResult,
        String continuousLoadUnit,
        Double temperatureIncreaseResult,
        String temperatureIncreaseUnit,
        Integer score
) {
    public static NominalLoadTestViewModel from(NominalLoadTest nominalLoadTest) {
        TestBase continuousLoad = nominalLoadTest.getContinuousLoad();
        TestBase temperatureIncrease = nominalLoadTest.getTemperatureIncrease();

        return new NominalLoadTestViewModel(
                nominalLoadTest.getId(),
                continuousLoad.getResult(),
                continuousLoad.getUnit().getSymbol(),
                temperatureIncrease.getResult(),
                temperatureIncrease.getUnit().getSymbol(),
                nominalLoadTest.getScore()
        );
    }
}
