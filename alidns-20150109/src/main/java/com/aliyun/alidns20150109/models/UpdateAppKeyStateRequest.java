// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class UpdateAppKeyStateRequest extends TeaModel {
    /**
     * <p>The ID of the public DNS AppKey to query or operate.</p>
     * 
     * <strong>example:</strong>
     * <p>123456_789012</p>
     */
    @NameInMap("AppKeyId")
    public String appKeyId;

    /**
     * <p>Specifies the language for requests and responses. Valid values: zh for Chinese, en for English. Default value: zh.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The target status of the AppKey. Valid values: OPENED indicates that the AppKey is enabled, and CLOSED indicates that the AppKey is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>OPENED</p>
     */
    @NameInMap("State")
    public String state;

    public static UpdateAppKeyStateRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAppKeyStateRequest self = new UpdateAppKeyStateRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAppKeyStateRequest setAppKeyId(String appKeyId) {
        this.appKeyId = appKeyId;
        return this;
    }
    public String getAppKeyId() {
        return this.appKeyId;
    }

    public UpdateAppKeyStateRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateAppKeyStateRequest setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

}
