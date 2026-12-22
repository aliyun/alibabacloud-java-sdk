// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class ValidateDnsGtmCnameRrCanUseRequest extends TeaModel {
    /**
     * <p>The CNAME access mode. Valid values: CUSTOM (custom), SYSTEM_ASSIGN (system-assigned).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CUSTOM</p>
     */
    @NameInMap("CnameMode")
    public String cnameMode;

    /**
     * <p>The custom CNAME host record to be checked.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>www</p>
     */
    @NameInMap("CnameRr")
    public String cnameRr;

    /**
     * <p>The CNAME access type. Valid values: PUBLIC (Internet-facing).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLIC</p>
     */
    @NameInMap("CnameType")
    public String cnameType;

    /**
     * <p>The primary domain name used for CNAME access.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("CnameZone")
    public String cnameZone;

    /**
     * <p>The ID of the GTM instance whose hostname is to be checked.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gtm-cn-wwo3a3hbz**</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The language of the response. Valid values: zh for Chinese, en for English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static ValidateDnsGtmCnameRrCanUseRequest build(java.util.Map<String, ?> map) throws Exception {
        ValidateDnsGtmCnameRrCanUseRequest self = new ValidateDnsGtmCnameRrCanUseRequest();
        return TeaModel.build(map, self);
    }

    public ValidateDnsGtmCnameRrCanUseRequest setCnameMode(String cnameMode) {
        this.cnameMode = cnameMode;
        return this;
    }
    public String getCnameMode() {
        return this.cnameMode;
    }

    public ValidateDnsGtmCnameRrCanUseRequest setCnameRr(String cnameRr) {
        this.cnameRr = cnameRr;
        return this;
    }
    public String getCnameRr() {
        return this.cnameRr;
    }

    public ValidateDnsGtmCnameRrCanUseRequest setCnameType(String cnameType) {
        this.cnameType = cnameType;
        return this;
    }
    public String getCnameType() {
        return this.cnameType;
    }

    public ValidateDnsGtmCnameRrCanUseRequest setCnameZone(String cnameZone) {
        this.cnameZone = cnameZone;
        return this;
    }
    public String getCnameZone() {
        return this.cnameZone;
    }

    public ValidateDnsGtmCnameRrCanUseRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ValidateDnsGtmCnameRrCanUseRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
