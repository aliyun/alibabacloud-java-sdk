// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth20190307.models;

import com.aliyun.tea.*;

public class Vehicle5ItemQueryRequest extends TeaModel {
    /**
     * <p>The parameter type.</p>
     * <ul>
     * <li><strong>normal</strong>: Unencrypted.</li>
     * <li><strong>md5</strong>: MD5-encrypted.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>normal</p>
     */
    @NameInMap("ParamType")
    public String paramType;

    /**
     * <p>The license plate number.</p>
     * <blockquote>
     * <ul>
     * <li>If ParamType is set to normal, enter the plaintext.</li>
     * <li>If ParamType is set to md5, enter the plaintext of the license plate number excluding the last two characters, followed by the 32-bit lowercase MD5 hash of the last two characters.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>陕A9****</p>
     */
    @NameInMap("VehicleNum")
    public String vehicleNum;

    /**
     * <p>The vehicle type.</p>
     * <blockquote>
     * <ul>
     * <li>02: Regular small passenger vehicle</li>
     * <li>52: New energy small passenger vehicle</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>02</p>
     */
    @NameInMap("VehicleType")
    public String vehicleType;

    public static Vehicle5ItemQueryRequest build(java.util.Map<String, ?> map) throws Exception {
        Vehicle5ItemQueryRequest self = new Vehicle5ItemQueryRequest();
        return TeaModel.build(map, self);
    }

    public Vehicle5ItemQueryRequest setParamType(String paramType) {
        this.paramType = paramType;
        return this;
    }
    public String getParamType() {
        return this.paramType;
    }

    public Vehicle5ItemQueryRequest setVehicleNum(String vehicleNum) {
        this.vehicleNum = vehicleNum;
        return this;
    }
    public String getVehicleNum() {
        return this.vehicleNum;
    }

    public Vehicle5ItemQueryRequest setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
        return this;
    }
    public String getVehicleType() {
        return this.vehicleType;
    }

}
