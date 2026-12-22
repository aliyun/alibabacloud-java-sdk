// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class UpdateCloudGtmInstanceConfigAlertRequest extends TeaModel {
    /**
     * <p>The language of the response. Valid values:</p>
     * <ul>
     * <li>zh-CN: Chinese.</li>
     * <li>en-US: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("AcceptLanguage")
    public String acceptLanguage;

    /**
     * <p>The list of alert configurations.</p>
     */
    @NameInMap("AlertConfig")
    public java.util.List<UpdateCloudGtmInstanceConfigAlertRequestAlertConfig> alertConfig;

    /**
     * <p>The list of alert notification groups.</p>
     */
    @NameInMap("AlertGroup")
    public java.util.List<String> alertGroup;

    /**
     * <p>The alert configuration mode of the instance. Valid values:</p>
     * <ul>
     * <li><p>global: Inherits the instance alert configuration. The instance uses the instance alert configuration.</p>
     * </li>
     * <li><p>instance_config: Uses a custom alert configuration.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>global</p>
     */
    @NameInMap("AlertMode")
    public String alertMode;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the token. Make sure that the token is unique among different requests. The token can contain a maximum of 64 ASCII characters.</p>
     * 
     * <strong>example:</strong>
     * <p>1ae05db4-10e7-11ef-b126-00163e24**22</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The ID of the domain name instance configuration. You can configure both A and AAAA records for the same access domain name and GTM instance. In this case, two domain name instance configurations are generated for the GTM instance. The ConfigId uniquely identifies a domain name instance configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>Config-000**11</p>
     */
    @NameInMap("ConfigId")
    public String configId;

    /**
     * <p>The ID of the Global Traffic Manager (GTM) 3.0 instance.</p>
     * 
     * <strong>example:</strong>
     * <p>gtm-cn-zz11t58**0s</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    public static UpdateCloudGtmInstanceConfigAlertRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCloudGtmInstanceConfigAlertRequest self = new UpdateCloudGtmInstanceConfigAlertRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCloudGtmInstanceConfigAlertRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public UpdateCloudGtmInstanceConfigAlertRequest setAlertConfig(java.util.List<UpdateCloudGtmInstanceConfigAlertRequestAlertConfig> alertConfig) {
        this.alertConfig = alertConfig;
        return this;
    }
    public java.util.List<UpdateCloudGtmInstanceConfigAlertRequestAlertConfig> getAlertConfig() {
        return this.alertConfig;
    }

    public UpdateCloudGtmInstanceConfigAlertRequest setAlertGroup(java.util.List<String> alertGroup) {
        this.alertGroup = alertGroup;
        return this;
    }
    public java.util.List<String> getAlertGroup() {
        return this.alertGroup;
    }

    public UpdateCloudGtmInstanceConfigAlertRequest setAlertMode(String alertMode) {
        this.alertMode = alertMode;
        return this;
    }
    public String getAlertMode() {
        return this.alertMode;
    }

    public UpdateCloudGtmInstanceConfigAlertRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateCloudGtmInstanceConfigAlertRequest setConfigId(String configId) {
        this.configId = configId;
        return this;
    }
    public String getConfigId() {
        return this.configId;
    }

    public UpdateCloudGtmInstanceConfigAlertRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public static class UpdateCloudGtmInstanceConfigAlertRequestAlertConfig extends TeaModel {
        /**
         * <p>Specifies whether to configure DingTalk alert notifications. Valid values:</p>
         * <ul>
         * <li><p>true: Configured. A DingTalk notification is sent when an alert event occurs.</p>
         * </li>
         * <li><p>false: Not configured.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DingtalkNotice")
        public Boolean dingtalkNotice;

        /**
         * <p>Specifies whether to configure email alert notifications. Valid values:</p>
         * <ul>
         * <li><p>true: Configured. An email notification is sent when an alert event occurs.</p>
         * </li>
         * <li><p>false: Not configured.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EmailNotice")
        public Boolean emailNotice;

        /**
         * <p>The alert event type. Valid values:</p>
         * <ul>
         * <li><p>addr_alert: The address is unavailable.</p>
         * </li>
         * <li><p>addr_resume: The address recovers to active.</p>
         * </li>
         * <li><p>addr_pool_unavailable: The IPAM pool is unavailable.</p>
         * </li>
         * <li><p>addr_pool_available: The IPAM pool recovers to active.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>addr_alert</p>
         */
        @NameInMap("NoticeType")
        public String noticeType;

        /**
         * <p>Specifies whether to configure SMS alert notifications. Valid values:</p>
         * <ul>
         * <li><p>true: Configured. An SMS notification is sent when an alert event occurs.</p>
         * </li>
         * <li><p>false: Not configured.</p>
         * </li>
         * </ul>
         * <p>SMS notifications are supported only on the China site and are not supported on the International site.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SmsNotice")
        public Boolean smsNotice;

        public static UpdateCloudGtmInstanceConfigAlertRequestAlertConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateCloudGtmInstanceConfigAlertRequestAlertConfig self = new UpdateCloudGtmInstanceConfigAlertRequestAlertConfig();
            return TeaModel.build(map, self);
        }

        public UpdateCloudGtmInstanceConfigAlertRequestAlertConfig setDingtalkNotice(Boolean dingtalkNotice) {
            this.dingtalkNotice = dingtalkNotice;
            return this;
        }
        public Boolean getDingtalkNotice() {
            return this.dingtalkNotice;
        }

        public UpdateCloudGtmInstanceConfigAlertRequestAlertConfig setEmailNotice(Boolean emailNotice) {
            this.emailNotice = emailNotice;
            return this;
        }
        public Boolean getEmailNotice() {
            return this.emailNotice;
        }

        public UpdateCloudGtmInstanceConfigAlertRequestAlertConfig setNoticeType(String noticeType) {
            this.noticeType = noticeType;
            return this;
        }
        public String getNoticeType() {
            return this.noticeType;
        }

        public UpdateCloudGtmInstanceConfigAlertRequestAlertConfig setSmsNotice(Boolean smsNotice) {
            this.smsNotice = smsNotice;
            return this;
        }
        public Boolean getSmsNotice() {
            return this.smsNotice;
        }

    }

}
