package be.kdg.springprojectebike.webapi.dto.response.mapper;

import be.kdg.springprojectebike.domain.bike.Battery;
import be.kdg.springprojectebike.domain.bike.Bike;
import be.kdg.springprojectebike.domain.bike.CustomerBike;
import be.kdg.springprojectebike.domain.bike.Motor;
import be.kdg.springprojectebike.domain.test.PlannedTest;
import be.kdg.springprojectebike.domain.test.Test;
import be.kdg.springprojectebike.domain.test.TestPlannedTest;
import be.kdg.springprojectebike.webapi.dto.response.TestBenchDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-06-02T11:22:58+0200",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.12.1.jar, environment: Java 21.0.4 (Oracle Corporation)"
)
@Component
public class TestBenchMapperImpl implements TestBenchMapper {

    @Override
    public TestBenchDto toDto(TestPlannedTest testPlannedTest) {
        if ( testPlannedTest == null ) {
            return null;
        }

        String type = null;
        Integer batteryCapacity = null;
        Integer maxSupport = null;
        Integer enginePowerMax = null;
        Integer enginePowerNominal = null;
        Integer engineTorque = null;

        type = testPlannedTestPlannedTestTestName( testPlannedTest );
        Double capacity = testPlannedTestTestCustomerBikeBatteryCapacity( testPlannedTest );
        if ( capacity != null ) {
            batteryCapacity = capacity.intValue();
        }
        maxSupport = testPlannedTestTestCustomerBikeBikeMotorMaxSupport( testPlannedTest );
        enginePowerMax = testPlannedTestTestCustomerBikeBikeMotorMaxMotorPower( testPlannedTest );
        enginePowerNominal = testPlannedTestTestCustomerBikeBikeMotorNominalMotorPower( testPlannedTest );
        engineTorque = testPlannedTestTestCustomerBikeBikeMotorMotorTorque( testPlannedTest );

        TestBenchDto testBenchDto = new TestBenchDto( type, batteryCapacity, maxSupport, enginePowerMax, enginePowerNominal, engineTorque );

        return testBenchDto;
    }

    private String testPlannedTestPlannedTestTestName(TestPlannedTest testPlannedTest) {
        PlannedTest plannedTest = testPlannedTest.getPlannedTest();
        if ( plannedTest == null ) {
            return null;
        }
        return plannedTest.getTestName();
    }

    private Double testPlannedTestTestCustomerBikeBatteryCapacity(TestPlannedTest testPlannedTest) {
        Test test = testPlannedTest.getTest();
        if ( test == null ) {
            return null;
        }
        CustomerBike customerBike = test.getCustomerBike();
        if ( customerBike == null ) {
            return null;
        }
        Battery battery = customerBike.getBattery();
        if ( battery == null ) {
            return null;
        }
        return battery.getCapacity();
    }

    private Integer testPlannedTestTestCustomerBikeBikeMotorMaxSupport(TestPlannedTest testPlannedTest) {
        Test test = testPlannedTest.getTest();
        if ( test == null ) {
            return null;
        }
        CustomerBike customerBike = test.getCustomerBike();
        if ( customerBike == null ) {
            return null;
        }
        Bike bike = customerBike.getBike();
        if ( bike == null ) {
            return null;
        }
        Motor motor = bike.getMotor();
        if ( motor == null ) {
            return null;
        }
        return motor.getMaxSupport();
    }

    private Integer testPlannedTestTestCustomerBikeBikeMotorMaxMotorPower(TestPlannedTest testPlannedTest) {
        Test test = testPlannedTest.getTest();
        if ( test == null ) {
            return null;
        }
        CustomerBike customerBike = test.getCustomerBike();
        if ( customerBike == null ) {
            return null;
        }
        Bike bike = customerBike.getBike();
        if ( bike == null ) {
            return null;
        }
        Motor motor = bike.getMotor();
        if ( motor == null ) {
            return null;
        }
        return motor.getMaxMotorPower();
    }

    private Integer testPlannedTestTestCustomerBikeBikeMotorNominalMotorPower(TestPlannedTest testPlannedTest) {
        Test test = testPlannedTest.getTest();
        if ( test == null ) {
            return null;
        }
        CustomerBike customerBike = test.getCustomerBike();
        if ( customerBike == null ) {
            return null;
        }
        Bike bike = customerBike.getBike();
        if ( bike == null ) {
            return null;
        }
        Motor motor = bike.getMotor();
        if ( motor == null ) {
            return null;
        }
        return motor.getNominalMotorPower();
    }

    private Integer testPlannedTestTestCustomerBikeBikeMotorMotorTorque(TestPlannedTest testPlannedTest) {
        Test test = testPlannedTest.getTest();
        if ( test == null ) {
            return null;
        }
        CustomerBike customerBike = test.getCustomerBike();
        if ( customerBike == null ) {
            return null;
        }
        Bike bike = customerBike.getBike();
        if ( bike == null ) {
            return null;
        }
        Motor motor = bike.getMotor();
        if ( motor == null ) {
            return null;
        }
        return motor.getMotorTorque();
    }
}
