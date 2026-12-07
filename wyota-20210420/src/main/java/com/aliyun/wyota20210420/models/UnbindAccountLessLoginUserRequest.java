// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class UnbindAccountLessLoginUserRequest extends TeaModel {
    /**
     * <p>The serial number of the hardware terminal to dissociate.</p>
     * 
     * <strong>example:</strong>
     * <p>ODN49YQCPQYC****</p>
     */
    @NameInMap("SerialNumber")
    public String serialNumber;

    /**
     * <p>The unique identifier of the terminal to dissociate.</p>
     * 
     * <strong>example:</strong>
     * <p>04873D3898B51A7DF2455C1E1DC9****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static UnbindAccountLessLoginUserRequest build(java.util.Map<String, ?> map) throws Exception {
        UnbindAccountLessLoginUserRequest self = new UnbindAccountLessLoginUserRequest();
        return TeaModel.build(map, self);
    }

    public UnbindAccountLessLoginUserRequest setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
        return this;
    }
    public String getSerialNumber() {
        return this.serialNumber;
    }

    public UnbindAccountLessLoginUserRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
