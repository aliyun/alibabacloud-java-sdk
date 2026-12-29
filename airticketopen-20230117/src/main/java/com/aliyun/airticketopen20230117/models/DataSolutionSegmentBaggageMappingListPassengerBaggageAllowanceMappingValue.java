// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue extends TeaModel {
    /**
     * <p>The number of pieces of checked baggage</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("baggage_amount")
    public Integer baggageAmount;

    /**
     * <p>The weight of checked baggage</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("baggage_weight")
    public Integer baggageWeight;

    /**
     * <p>The unit of weight for checked baggage.</p>
     * 
     * <strong>example:</strong>
     * <p>KG</p>
     */
    @NameInMap("baggage_weight_unit")
    public String baggageWeightUnit;

    /**
     * <p>Indicates whether this is the weight of all checked baggage</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("is_all_weight")
    public Boolean isAllWeight;

    /**
     * <p>The number of pieces of carry-on baggage</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("carry_on_amount")
    public Integer carryOnAmount;

    /**
     * <p>The weight of carry-on baggage</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("carry_on_weight")
    public Integer carryOnWeight;

    /**
     * <p>The unit of weight for carry-on baggage.</p>
     * 
     * <strong>example:</strong>
     * <p>KG</p>
     */
    @NameInMap("carry_on_weight_unit")
    public String carryOnWeightUnit;

    /**
     * <p>Indicates whether this is the weight of all carry-on baggage</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("is_all_carry_on_weight")
    public Boolean isAllCarryOnWeight;

    /**
     * <p>The length limit for carry-on baggage in centimeters.</p>
     * 
     * <strong>example:</strong>
     * <p>55</p>
     */
    @NameInMap("carry_length")
    public Integer carryLength;

    /**
     * <p>The width limit for carry-on baggage in centimeters.</p>
     * 
     * <strong>example:</strong>
     * <p>40</p>
     */
    @NameInMap("carry_width")
    public Integer carryWidth;

    /**
     * <p>The height limit for carry-on baggage in centimeters.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("carry_height")
    public Integer carryHeight;

    /**
     * <p>The sum of the length, width, and height limits for carry-on baggage in centimeters.</p>
     * 
     * <strong>example:</strong>
     * <p>115</p>
     */
    @NameInMap("carry_sum_of_length_width_height")
    public Integer carrySumOfLengthWidthHeight;

    /**
     * <p>The length limit for checked baggage in centimeters.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("length")
    public Integer length;

    /**
     * <p>The width limit for checked baggage in centimeters.</p>
     * 
     * <strong>example:</strong>
     * <p>40</p>
     */
    @NameInMap("width")
    public Integer width;

    /**
     * <p>The height limit for checked baggage in centimeters.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("height")
    public Integer height;

    /**
     * <p>The sum of the length, width, and height limits for checked baggage in centimeters.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("sum_of_length_width_height")
    public Integer sumOfLengthWidthHeight;

    public static DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue build(java.util.Map<String, ?> map) throws Exception {
        DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue self = new DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue();
        return TeaModel.build(map, self);
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setBaggageAmount(Integer baggageAmount) {
        this.baggageAmount = baggageAmount;
        return this;
    }
    public Integer getBaggageAmount() {
        return this.baggageAmount;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setBaggageWeight(Integer baggageWeight) {
        this.baggageWeight = baggageWeight;
        return this;
    }
    public Integer getBaggageWeight() {
        return this.baggageWeight;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setBaggageWeightUnit(String baggageWeightUnit) {
        this.baggageWeightUnit = baggageWeightUnit;
        return this;
    }
    public String getBaggageWeightUnit() {
        return this.baggageWeightUnit;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setIsAllWeight(Boolean isAllWeight) {
        this.isAllWeight = isAllWeight;
        return this;
    }
    public Boolean getIsAllWeight() {
        return this.isAllWeight;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setCarryOnAmount(Integer carryOnAmount) {
        this.carryOnAmount = carryOnAmount;
        return this;
    }
    public Integer getCarryOnAmount() {
        return this.carryOnAmount;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setCarryOnWeight(Integer carryOnWeight) {
        this.carryOnWeight = carryOnWeight;
        return this;
    }
    public Integer getCarryOnWeight() {
        return this.carryOnWeight;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setCarryOnWeightUnit(String carryOnWeightUnit) {
        this.carryOnWeightUnit = carryOnWeightUnit;
        return this;
    }
    public String getCarryOnWeightUnit() {
        return this.carryOnWeightUnit;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setIsAllCarryOnWeight(Boolean isAllCarryOnWeight) {
        this.isAllCarryOnWeight = isAllCarryOnWeight;
        return this;
    }
    public Boolean getIsAllCarryOnWeight() {
        return this.isAllCarryOnWeight;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setCarryLength(Integer carryLength) {
        this.carryLength = carryLength;
        return this;
    }
    public Integer getCarryLength() {
        return this.carryLength;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setCarryWidth(Integer carryWidth) {
        this.carryWidth = carryWidth;
        return this;
    }
    public Integer getCarryWidth() {
        return this.carryWidth;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setCarryHeight(Integer carryHeight) {
        this.carryHeight = carryHeight;
        return this;
    }
    public Integer getCarryHeight() {
        return this.carryHeight;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setCarrySumOfLengthWidthHeight(Integer carrySumOfLengthWidthHeight) {
        this.carrySumOfLengthWidthHeight = carrySumOfLengthWidthHeight;
        return this;
    }
    public Integer getCarrySumOfLengthWidthHeight() {
        return this.carrySumOfLengthWidthHeight;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setLength(Integer length) {
        this.length = length;
        return this;
    }
    public Integer getLength() {
        return this.length;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setWidth(Integer width) {
        this.width = width;
        return this;
    }
    public Integer getWidth() {
        return this.width;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setHeight(Integer height) {
        this.height = height;
        return this;
    }
    public Integer getHeight() {
        return this.height;
    }

    public DataSolutionSegmentBaggageMappingListPassengerBaggageAllowanceMappingValue setSumOfLengthWidthHeight(Integer sumOfLengthWidthHeight) {
        this.sumOfLengthWidthHeight = sumOfLengthWidthHeight;
        return this;
    }
    public Integer getSumOfLengthWidthHeight() {
        return this.sumOfLengthWidthHeight;
    }

}
