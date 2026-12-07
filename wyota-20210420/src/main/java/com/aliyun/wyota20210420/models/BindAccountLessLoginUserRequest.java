// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class BindAccountLessLoginUserRequest extends TeaModel {
    /**
     * <p>The ID of the user to be bound.</p>
     * 
     * <strong>example:</strong>
     * <p>user-001</p>
     */
    @NameInMap("EndUserId")
    public String endUserId;

    /**
     * <p>The serial number of the hardware terminal to which the passwordless logon user is to be bound.</p>
     * 
     * <strong>example:</strong>
     * <p>ODN49YQCPQYC****</p>
     */
    @NameInMap("SerialNumber")
    public String serialNumber;

    /**
     * <p>The unique identifier of the terminal to which the passwordless logon user is to be bound.</p>
     * 
     * <strong>example:</strong>
     * <p>04873D3898B51A7DF2455C1E1DC9****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static BindAccountLessLoginUserRequest build(java.util.Map<String, ?> map) throws Exception {
        BindAccountLessLoginUserRequest self = new BindAccountLessLoginUserRequest();
        return TeaModel.build(map, self);
    }

    public BindAccountLessLoginUserRequest setEndUserId(String endUserId) {
        this.endUserId = endUserId;
        return this;
    }
    public String getEndUserId() {
        return this.endUserId;
    }

    public BindAccountLessLoginUserRequest setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
        return this;
    }
    public String getSerialNumber() {
        return this.serialNumber;
    }

    public BindAccountLessLoginUserRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
