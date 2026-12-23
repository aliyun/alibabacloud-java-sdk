// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class Car extends TeaModel {
    /**
     * <p>The bounding box of the vehicle.</p>
     */
    @NameInMap("Boundary")
    public Boundary boundary;

    /**
     * <p>The vehicle color. Valid values:</p>
     * <ul>
     * <li><p>white: White.</p>
     * </li>
     * <li><p>grey: Grey.</p>
     * </li>
     * <li><p>yellow: Yellow.</p>
     * </li>
     * <li><p>red: Red.</p>
     * </li>
     * <li><p>green: Green.</p>
     * </li>
     * <li><p>blue: Blue.</p>
     * </li>
     * <li><p>black: Black.</p>
     * </li>
     * <li><p>purple: Purple.</p>
     * </li>
     * <li><p>brown: Brown.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>white</p>
     */
    @NameInMap("CarColor")
    public String carColor;

    /**
     * <p>The confidence level of the vehicle color. The value ranges from 0 (lowest confidence level) to 1 (highest confidence level).</p>
     * 
     * <strong>example:</strong>
     * <p>0.604</p>
     */
    @NameInMap("CarColorConfidence")
    public Double carColorConfidence;

    /**
     * <p>The vehicle type. Valid values:</p>
     * <ul>
     * <li><p>car: Car.</p>
     * </li>
     * <li><p>bus: Bus.</p>
     * </li>
     * <li><p>truck: Truck.</p>
     * </li>
     * <li><p>van: Van.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>van</p>
     */
    @NameInMap("CarType")
    public String carType;

    /**
     * <p>The confidence level of the vehicle type. The value ranges from 0 (lowest confidence level) to 1 (highest confidence level).</p>
     * 
     * <strong>example:</strong>
     * <p>0.516</p>
     */
    @NameInMap("CarTypeConfidence")
    public Double carTypeConfidence;

    /**
     * <p>The confidence level of the vehicle. The value ranges from 0 (lowest confidence level) to 1 (highest confidence level).</p>
     * 
     * <strong>example:</strong>
     * <p>0.999</p>
     */
    @NameInMap("Confidence")
    public Double confidence;

    /**
     * <p>The list of license plates.</p>
     */
    @NameInMap("LicensePlates")
    public java.util.List<LicensePlate> licensePlates;

    public static Car build(java.util.Map<String, ?> map) throws Exception {
        Car self = new Car();
        return TeaModel.build(map, self);
    }

    public Car setBoundary(Boundary boundary) {
        this.boundary = boundary;
        return this;
    }
    public Boundary getBoundary() {
        return this.boundary;
    }

    public Car setCarColor(String carColor) {
        this.carColor = carColor;
        return this;
    }
    public String getCarColor() {
        return this.carColor;
    }

    public Car setCarColorConfidence(Double carColorConfidence) {
        this.carColorConfidence = carColorConfidence;
        return this;
    }
    public Double getCarColorConfidence() {
        return this.carColorConfidence;
    }

    public Car setCarType(String carType) {
        this.carType = carType;
        return this;
    }
    public String getCarType() {
        return this.carType;
    }

    public Car setCarTypeConfidence(Double carTypeConfidence) {
        this.carTypeConfidence = carTypeConfidence;
        return this;
    }
    public Double getCarTypeConfidence() {
        return this.carTypeConfidence;
    }

    public Car setConfidence(Double confidence) {
        this.confidence = confidence;
        return this;
    }
    public Double getConfidence() {
        return this.confidence;
    }

    public Car setLicensePlates(java.util.List<LicensePlate> licensePlates) {
        this.licensePlates = licensePlates;
        return this;
    }
    public java.util.List<LicensePlate> getLicensePlates() {
        return this.licensePlates;
    }

}
