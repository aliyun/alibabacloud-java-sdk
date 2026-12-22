// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class UpdateCloudGtmGlobalAlertRequest extends TeaModel {
    /**
     * <p>The language in which the response is returned. Valid values:</p>
     * <ul>
     * <li><p>zh-CN: Chinese.</p>
     * </li>
     * <li><p>en-US: English.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>en-US</p>
     */
    @NameInMap("AcceptLanguage")
    public String acceptLanguage;

    /**
     * <p>The list of alert configurations.</p>
     */
    @NameInMap("AlertConfig")
    public java.util.List<UpdateCloudGtmGlobalAlertRequestAlertConfig> alertConfig;

    /**
     * <p>The list of alert notification groups.</p>
     */
    @NameInMap("AlertGroup")
    public java.util.List<String> alertGroup;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can customize the value of this parameter, but you must ensure that it is unique among different requests. The value can be up to 64 ASCII characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>1ae05db4-10e7-11ef-b126-00163e24**22</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    public static UpdateCloudGtmGlobalAlertRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCloudGtmGlobalAlertRequest self = new UpdateCloudGtmGlobalAlertRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCloudGtmGlobalAlertRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public UpdateCloudGtmGlobalAlertRequest setAlertConfig(java.util.List<UpdateCloudGtmGlobalAlertRequestAlertConfig> alertConfig) {
        this.alertConfig = alertConfig;
        return this;
    }
    public java.util.List<UpdateCloudGtmGlobalAlertRequestAlertConfig> getAlertConfig() {
        return this.alertConfig;
    }

    public UpdateCloudGtmGlobalAlertRequest setAlertGroup(java.util.List<String> alertGroup) {
        this.alertGroup = alertGroup;
        return this;
    }
    public java.util.List<String> getAlertGroup() {
        return this.alertGroup;
    }

    public UpdateCloudGtmGlobalAlertRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class UpdateCloudGtmGlobalAlertRequestAlertConfig extends TeaModel {
        /**
         * <p>Specifies whether to configure DingTalk alert notifications. Valid values:</p>
         * <ul>
         * <li>true: Configured. A DingTalk notification is sent when an alert is triggered.</li>
         * <li>false: Not configured.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("DingtalkNotice")
        public Boolean dingtalkNotice;

        /**
         * <p>Specifies whether to configure email alert notifications. Valid values:</p>
         * <ul>
         * <li><p>true: Configured. An email notification is sent when an alert is triggered.</p>
         * </li>
         * <li><p>false or null: Not configured.</p>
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
         * <li><p>addr_resume: The address is available.</p>
         * </li>
         * <li><p>addr_pool_unavailable: The address pool is unavailable.</p>
         * </li>
         * <li><p>addr_pool_available: The address pool is available.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>addr_alert</p>
         */
        @NameInMap("NoticeType")
        public String noticeType;

        /**
         * <p>The queries per second (QPS) threshold.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("QpsThreshold")
        public Long qpsThreshold;

        /**
         * <p>Specifies whether to configure SMS alert notifications. Valid values:</p>
         * <ul>
         * <li>true: Configured. An SMS notification is sent when an alert is triggered.</li>
         * <li>false or null: Not configured.</li>
         * </ul>
         * <p>SMS notifications are supported only on the Alibaba Cloud China site and are not supported on the Alibaba Cloud International site.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SmsNotice")
        public Boolean smsNotice;

        /**
         * <p>The threshold. This parameter is supported only for spike and drop metrics.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Threshold")
        public Integer threshold;

        public static UpdateCloudGtmGlobalAlertRequestAlertConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateCloudGtmGlobalAlertRequestAlertConfig self = new UpdateCloudGtmGlobalAlertRequestAlertConfig();
            return TeaModel.build(map, self);
        }

        public UpdateCloudGtmGlobalAlertRequestAlertConfig setDingtalkNotice(Boolean dingtalkNotice) {
            this.dingtalkNotice = dingtalkNotice;
            return this;
        }
        public Boolean getDingtalkNotice() {
            return this.dingtalkNotice;
        }

        public UpdateCloudGtmGlobalAlertRequestAlertConfig setEmailNotice(Boolean emailNotice) {
            this.emailNotice = emailNotice;
            return this;
        }
        public Boolean getEmailNotice() {
            return this.emailNotice;
        }

        public UpdateCloudGtmGlobalAlertRequestAlertConfig setNoticeType(String noticeType) {
            this.noticeType = noticeType;
            return this;
        }
        public String getNoticeType() {
            return this.noticeType;
        }

        public UpdateCloudGtmGlobalAlertRequestAlertConfig setQpsThreshold(Long qpsThreshold) {
            this.qpsThreshold = qpsThreshold;
            return this;
        }
        public Long getQpsThreshold() {
            return this.qpsThreshold;
        }

        public UpdateCloudGtmGlobalAlertRequestAlertConfig setSmsNotice(Boolean smsNotice) {
            this.smsNotice = smsNotice;
            return this;
        }
        public Boolean getSmsNotice() {
            return this.smsNotice;
        }

        public UpdateCloudGtmGlobalAlertRequestAlertConfig setThreshold(Integer threshold) {
            this.threshold = threshold;
            return this;
        }
        public Integer getThreshold() {
            return this.threshold;
        }

    }

}
