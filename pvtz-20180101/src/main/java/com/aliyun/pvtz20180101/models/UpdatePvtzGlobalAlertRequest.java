// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class UpdatePvtzGlobalAlertRequest extends TeaModel {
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
    public java.util.List<UpdatePvtzGlobalAlertRequestAlertConfig> alertConfig;

    /**
     * <p>The list of contact groups that receive alert notifications.</p>
     */
    @NameInMap("AlertGroup")
    public java.util.List<String> alertGroup;

    /**
     * <p>The client token used for backend request tracking.</p>
     * 
     * <strong>example:</strong>
     * <p>7b96f4c93d52450b8a6a19c720de4831</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    public static UpdatePvtzGlobalAlertRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePvtzGlobalAlertRequest self = new UpdatePvtzGlobalAlertRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePvtzGlobalAlertRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public UpdatePvtzGlobalAlertRequest setAlertConfig(java.util.List<UpdatePvtzGlobalAlertRequestAlertConfig> alertConfig) {
        this.alertConfig = alertConfig;
        return this;
    }
    public java.util.List<UpdatePvtzGlobalAlertRequestAlertConfig> getAlertConfig() {
        return this.alertConfig;
    }

    public UpdatePvtzGlobalAlertRequest setAlertGroup(java.util.List<String> alertGroup) {
        this.alertGroup = alertGroup;
        return this;
    }
    public java.util.List<String> getAlertGroup() {
        return this.alertGroup;
    }

    public UpdatePvtzGlobalAlertRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class UpdatePvtzGlobalAlertRequestAlertConfig extends TeaModel {
        /**
         * <p>Specifies whether to enable DingTalk notifications. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DingtalkNotice")
        public Boolean dingtalkNotice;

        /**
         * <p>Specifies whether to enable email notifications. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         */
        @NameInMap("EmailNotice")
        public Boolean emailNotice;

        /**
         * <p>The alert event type. Valid values:</p>
         * <ul>
         * <li>resolve_success_decrease_ratio: A sudden drop in the DNS resolution success rate.</li>
         * <li>resolve_qps_increase_ratio: A sudden increase in queries per second (QPS).</li>
         * <li>resolve_qps_decrease_ratio: A sudden drop in QPS.</li>
         * <li>resolve_rt_avg: The average DNS resolution latency exceeds the threshold.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>resolve_rt_avg</p>
         */
        @NameInMap("NoticeType")
        public String noticeType;

        /**
         * <p>The QPS threshold.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("QpsThreshold")
        public Long qpsThreshold;

        /**
         * <p>Specifies whether to enable SMS notifications. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.
         * SMS notifications are disabled for users on the Alibaba Cloud International site.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SmsNotice")
        public Boolean smsNotice;

        /**
         * <p>The alert threshold. For a sudden drop in the DNS resolution success rate or a sudden increase or drop in QPS, enter a percentage value. For the average DNS resolution latency, enter a latency value in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>150</p>
         */
        @NameInMap("Threshold")
        public Integer threshold;

        public static UpdatePvtzGlobalAlertRequestAlertConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdatePvtzGlobalAlertRequestAlertConfig self = new UpdatePvtzGlobalAlertRequestAlertConfig();
            return TeaModel.build(map, self);
        }

        public UpdatePvtzGlobalAlertRequestAlertConfig setDingtalkNotice(Boolean dingtalkNotice) {
            this.dingtalkNotice = dingtalkNotice;
            return this;
        }
        public Boolean getDingtalkNotice() {
            return this.dingtalkNotice;
        }

        public UpdatePvtzGlobalAlertRequestAlertConfig setEmailNotice(Boolean emailNotice) {
            this.emailNotice = emailNotice;
            return this;
        }
        public Boolean getEmailNotice() {
            return this.emailNotice;
        }

        public UpdatePvtzGlobalAlertRequestAlertConfig setNoticeType(String noticeType) {
            this.noticeType = noticeType;
            return this;
        }
        public String getNoticeType() {
            return this.noticeType;
        }

        public UpdatePvtzGlobalAlertRequestAlertConfig setQpsThreshold(Long qpsThreshold) {
            this.qpsThreshold = qpsThreshold;
            return this;
        }
        public Long getQpsThreshold() {
            return this.qpsThreshold;
        }

        public UpdatePvtzGlobalAlertRequestAlertConfig setSmsNotice(Boolean smsNotice) {
            this.smsNotice = smsNotice;
            return this;
        }
        public Boolean getSmsNotice() {
            return this.smsNotice;
        }

        public UpdatePvtzGlobalAlertRequestAlertConfig setThreshold(Integer threshold) {
            this.threshold = threshold;
            return this;
        }
        public Integer getThreshold() {
            return this.threshold;
        }

    }

}
