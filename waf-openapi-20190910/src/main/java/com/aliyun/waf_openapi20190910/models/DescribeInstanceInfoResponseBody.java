// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeInstanceInfoResponseBody extends TeaModel {
    /**
     * <p>The details of the WAF instance.</p>
     */
    @NameInMap("InstanceInfo")
    public DescribeInstanceInfoResponseBodyInstanceInfo instanceInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeInstanceInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeInstanceInfoResponseBody self = new DescribeInstanceInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeInstanceInfoResponseBody setInstanceInfo(DescribeInstanceInfoResponseBodyInstanceInfo instanceInfo) {
        this.instanceInfo = instanceInfo;
        return this;
    }
    public DescribeInstanceInfoResponseBodyInstanceInfo getInstanceInfo() {
        return this.instanceInfo;
    }

    public DescribeInstanceInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeInstanceInfoResponseBodyInstanceInfo extends TeaModel {
        /**
         * <p>The expiration time of the WAF instance. The value is a UNIX timestamp. Unit: seconds.</p>
         * <blockquote>
         * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1512921600</p>
         */
        @NameInMap("EndDate")
        public Long endDate;

        /**
         * <p>Indicates whether the WAF instance has an overdue payment. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: The instance has an overdue payment.</li>
         * <li><strong>1</strong>: The instance does not have an overdue payment.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("InDebt")
        public Integer inDebt;

        /**
         * <p>The ID of the WAF instance.</p>
         * <blockquote>
         * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>waf-cn-tl32ast****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The activation status of the WAF instance. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: No WAF instance is activated within the current Alibaba Cloud account.</li>
         * <li><strong>1</strong>: A WAF subscription instance is active within the current Alibaba Cloud account.
         * &lt;props=&quot;china&quot;&gt;- <strong>2</strong>: A WAF instance that uses the pay-as-you-go billing method is active within the current Alibaba Cloud account.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PayType")
        public Integer payType;

        /**
         * <p>The region of the WAF instance. Valid values:</p>
         * <ul>
         * <li><strong>cn</strong>: the Chinese mainland.</li>
         * <li><strong>cn-hongkong</strong>: outside the Chinese mainland.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The available days of the trial WAF instance.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>Trial</strong> is set to <strong>1</strong>, which indicates that a trial WAF instance is active.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RemainDay")
        public Integer remainDay;

        /**
         * <p>Indicates whether the WAF instance has expired. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: The instance has expired.</li>
         * <li><strong>1</strong>: The instance has not expired.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The billing method of the WAF instance. Valid values:
         * &lt;props=&quot;china&quot;&gt;- <strong>Subscription</strong>: subscription.
         * &lt;props=&quot;china&quot;&gt;- <strong>PayAsYouGo</strong>: pay-as-you-go billing method.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;The billing method of the WAF instance. The value is fixed to <strong>Subscription</strong>, which indicates the subscription billing method.</p>
         * <blockquote>
         * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Subscription</p>
         */
        @NameInMap("SubscriptionType")
        public String subscriptionType;

        /**
         * <p>Indicates whether a trial WAF instance is activated within the current Alibaba Cloud account. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: No.</li>
         * <li><strong>1</strong>: Yes.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when a trial WAF instance is activated within the current Alibaba Cloud account.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Trial")
        public Integer trial;

        /**
         * <p>The edition of the WAF instance. Valid values:</p>
         * <p>&lt;props=&quot;china&quot;&gt;- <strong>version_3</strong>: Premium Edition in the Chinese mainland.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_4</strong>: Business Edition in the Chinese mainland.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_5</strong>: Ultimate Edition in the Chinese mainland.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_exclusive_cluster</strong>: Virtual Exclusive Cluster Edition in the Chinese mainland.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_hybrid_cloud_standard</strong>: Hybrid Cloud WAF in the Chinese mainland.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_pro_asia</strong>: Premium Edition outside the Chinese mainland.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_business_asia</strong>: Business Edition outside the Chinese mainland.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_enterprise_asia</strong>: Ultimate Edition outside the Chinese mainland.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_exclusive_cluster_asia</strong>: Virtual Exclusive Cluster Edition outside the Chinese mainland.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_hybrid_cloud_standard_asia</strong>: Hybrid Cloud WAF outside the Chinese mainland.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_elastic_bill</strong>: pay-as-you-go billing method edition.
         * &lt;props=&quot;china&quot;&gt;- <strong>version_elastic_bill_new</strong>: pay-as-you-go billing method 2.0 edition.</p>
         * <p>&lt;props=&quot;china&quot;&gt;If the returned value of the version parameter is not in the preceding list, confirm that you are using an Alibaba Cloud account on the Alibaba Cloud China site. </p>
         * <p>&lt;props=&quot;intl&quot;&gt;- <strong>version_pro_china</strong>: Premium Edition in the Chinese mainland.
         * &lt;props=&quot;intl&quot;&gt;- <strong>version_business_china</strong>: Business Edition in the Chinese mainland.
         * &lt;props=&quot;intl&quot;&gt;- <strong>version_enterprise_china</strong>: Ultimate Edition in the Chinese mainland.
         * &lt;props=&quot;intl&quot;&gt;- <strong>version_exclusive_china</strong>: Virtual Exclusive Cluster Edition in the Chinese mainland.
         * &lt;props=&quot;intl&quot;&gt;- <strong>version_hybrid_cloud_standard_china</strong>: Hybrid Cloud WAF in the Chinese mainland.
         * &lt;props=&quot;intl&quot;&gt;- <strong>version_pro</strong>: Premium Edition outside the Chinese mainland.
         * &lt;props=&quot;intl&quot;&gt;- <strong>version_business</strong>: Business Edition outside the Chinese mainland.
         * &lt;props=&quot;intl&quot;&gt;- <strong>version_enterprise</strong>: Ultimate Edition outside the Chinese mainland.
         * &lt;props=&quot;intl&quot;&gt;- <strong>version_exclusive</strong>: Virtual Exclusive Cluster Edition outside the Chinese mainland.
         * &lt;props=&quot;intl&quot;&gt;- <strong>version_hybrid_cloud_standard</strong>: Hybrid Cloud WAF outside the Chinese mainland.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;If the returned value of the version parameter is not in the preceding list, confirm that you are using an Alibaba Cloud account on the Alibaba Cloud International site.</p>
         * <blockquote>
         * <p>This parameter is not returned when <strong>PayType</strong> is set to <strong>0</strong>, which indicates that no WAF instance is activated.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>version_3</p>
         */
        @NameInMap("Version")
        public String version;

        public static DescribeInstanceInfoResponseBodyInstanceInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeInstanceInfoResponseBodyInstanceInfo self = new DescribeInstanceInfoResponseBodyInstanceInfo();
            return TeaModel.build(map, self);
        }

        public DescribeInstanceInfoResponseBodyInstanceInfo setEndDate(Long endDate) {
            this.endDate = endDate;
            return this;
        }
        public Long getEndDate() {
            return this.endDate;
        }

        public DescribeInstanceInfoResponseBodyInstanceInfo setInDebt(Integer inDebt) {
            this.inDebt = inDebt;
            return this;
        }
        public Integer getInDebt() {
            return this.inDebt;
        }

        public DescribeInstanceInfoResponseBodyInstanceInfo setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeInstanceInfoResponseBodyInstanceInfo setPayType(Integer payType) {
            this.payType = payType;
            return this;
        }
        public Integer getPayType() {
            return this.payType;
        }

        public DescribeInstanceInfoResponseBodyInstanceInfo setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public DescribeInstanceInfoResponseBodyInstanceInfo setRemainDay(Integer remainDay) {
            this.remainDay = remainDay;
            return this;
        }
        public Integer getRemainDay() {
            return this.remainDay;
        }

        public DescribeInstanceInfoResponseBodyInstanceInfo setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public DescribeInstanceInfoResponseBodyInstanceInfo setSubscriptionType(String subscriptionType) {
            this.subscriptionType = subscriptionType;
            return this;
        }
        public String getSubscriptionType() {
            return this.subscriptionType;
        }

        public DescribeInstanceInfoResponseBodyInstanceInfo setTrial(Integer trial) {
            this.trial = trial;
            return this;
        }
        public Integer getTrial() {
            return this.trial;
        }

        public DescribeInstanceInfoResponseBodyInstanceInfo setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

}
