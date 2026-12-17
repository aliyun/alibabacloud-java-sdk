// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class UpdatePvtzGlobalAlertShrinkRequest extends TeaModel {
    /**
     * <p>The supported language. Valid values:</p>
     * <ul>
     * <li>zh-CN: Chinese.</li>
     * <li>en-US: English.</li>
     * <li>ja: Japanese.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("AcceptLanguage")
    public String acceptLanguage;

    /**
     * <p>The list of global alert notification configurations.</p>
     */
    @NameInMap("AlertConfig")
    public String alertConfigShrink;

    /**
     * <p>The list of contact groups that receive alert notifications.</p>
     */
    @NameInMap("AlertGroup")
    public String alertGroupShrink;

    /**
     * <p>The client token used for backend request tracking.</p>
     * 
     * <strong>example:</strong>
     * <p>7b96f4c93d52450b8a6a19c720de4831</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    public static UpdatePvtzGlobalAlertShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePvtzGlobalAlertShrinkRequest self = new UpdatePvtzGlobalAlertShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePvtzGlobalAlertShrinkRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public UpdatePvtzGlobalAlertShrinkRequest setAlertConfigShrink(String alertConfigShrink) {
        this.alertConfigShrink = alertConfigShrink;
        return this;
    }
    public String getAlertConfigShrink() {
        return this.alertConfigShrink;
    }

    public UpdatePvtzGlobalAlertShrinkRequest setAlertGroupShrink(String alertGroupShrink) {
        this.alertGroupShrink = alertGroupShrink;
        return this;
    }
    public String getAlertGroupShrink() {
        return this.alertGroupShrink;
    }

    public UpdatePvtzGlobalAlertShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}
