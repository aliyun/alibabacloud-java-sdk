// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListQuotasMinEffectPlanResponseBody extends TeaModel {
    /**
     * <p>The details of the minimum available plan versions for the quotas.</p>
     */
    @NameInMap("Quotas")
    public java.util.List<ListQuotasMinEffectPlanResponseBodyQuotas> quotas;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>3C6CCEC4-6B88-4D4A-93E4-D47B3D92CF8F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListQuotasMinEffectPlanResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListQuotasMinEffectPlanResponseBody self = new ListQuotasMinEffectPlanResponseBody();
        return TeaModel.build(map, self);
    }

    public ListQuotasMinEffectPlanResponseBody setQuotas(java.util.List<ListQuotasMinEffectPlanResponseBodyQuotas> quotas) {
        this.quotas = quotas;
        return this;
    }
    public java.util.List<ListQuotasMinEffectPlanResponseBodyQuotas> getQuotas() {
        return this.quotas;
    }

    public ListQuotasMinEffectPlanResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListQuotasMinEffectPlanResponseBodyQuotasQuotaValueDetail extends TeaModel {
        /**
         * <p>Specifies whether the quota value is available in the plan version corresponding to the current site. Valid values:</p>
         * <ul>
         * <li>ture: Available.</li>
         * <li>false: Unavailable.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsEffect")
        public String isEffect;

        /**
         * <p>The minimum available plan version for the quota value. Valid values:</p>
         * <ul>
         * <li>basic: Basic plan.</li>
         * <li>medium: Standard plan.</li>
         * <li>high: Advanced plan.</li>
         * <li>enterprise_standard_cn: Enterprise plan.
         * The return value of this parameter follows these rules:</li>
         * <li>If the quota value is already available in the current version, the return value of this parameter is empty, which means the minimum available plan version is not displayed.</li>
         * <li>If the quota value is unavailable in the current version, the minimum available version is displayed.</li>
         * <li>If the current plan is already the Enterprise plan, this parameter is always empty.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>basic</p>
         */
        @NameInMap("MinEffectPlan")
        public String minEffectPlan;

        /**
         * <p>The quota value.</p>
         * 
         * <strong>example:</strong>
         * <p>quotaValue1</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListQuotasMinEffectPlanResponseBodyQuotasQuotaValueDetail build(java.util.Map<String, ?> map) throws Exception {
            ListQuotasMinEffectPlanResponseBodyQuotasQuotaValueDetail self = new ListQuotasMinEffectPlanResponseBodyQuotasQuotaValueDetail();
            return TeaModel.build(map, self);
        }

        public ListQuotasMinEffectPlanResponseBodyQuotasQuotaValueDetail setIsEffect(String isEffect) {
            this.isEffect = isEffect;
            return this;
        }
        public String getIsEffect() {
            return this.isEffect;
        }

        public ListQuotasMinEffectPlanResponseBodyQuotasQuotaValueDetail setMinEffectPlan(String minEffectPlan) {
            this.minEffectPlan = minEffectPlan;
            return this;
        }
        public String getMinEffectPlan() {
            return this.minEffectPlan;
        }

        public ListQuotasMinEffectPlanResponseBodyQuotasQuotaValueDetail setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListQuotasMinEffectPlanResponseBodyQuotas extends TeaModel {
        /**
         * <p>The quota name. Valid values:</p>
         * <ul>
         * <li><strong>waf:phase:http_anti_scan:actions</strong>: WAF scan protection - action enumeration.</li>
         * <li><strong>waf:phase:http_bot:actions</strong>: WAF bot management - all action enumerations.</li>
         * <li><strong>waf:phase:http_bot:http_custom_cc_dev:characteristic:fields</strong>: WAF bot management - custom device rate limiting statistical object enumeration.</li>
         * <li><strong>waf:phase:http_bot:http_custom_cc_ip:characteristic:fields</strong>: WAF bot management - custom IP rate limiting statistical object enumeration.</li>
         * <li><strong><strong>waf:phase:http_bot:match:symbols</strong></strong>: WAF bot management - match symbol enumeration.</li>
         * <li><strong>waf:phase:http_bot:http_custom_cc:characteristic:fields</strong>: WAF bot management - custom session rate limiting statistical object enumeration.</li>
         * <li><strong>waf:phase:http_bot:match:fields</strong>: WAF bot management - match field enumeration.</li>
         * <li><strong>waf:phase:http_whitelist:match:symbols</strong>: WAF whitelist - match symbol enumeration.</li>
         * <li><strong>waf:phase:http_whitelist:match:fields</strong>: WAF whitelist - match field enumeration.</li>
         * <li><strong>waf:phase:http_anti_scan:http_directory_traversal:characteristic:fields</strong>: WAF scan protection - folder traverse blocking statistical object enumeration.</li>
         * <li><strong>waf:phase:http_anti_scan:http_high_frequency:characteristic:fields</strong>: WAF scan protection - high-frequency scan blocking statistical object enumeration.</li>
         * <li><strong>waf:phase:http_anti_scan:match:symbols</strong>: WAF scan protection - match symbol enumeration.</li>
         * <li><strong>waf:phase:http_anti_scan:match:fields</strong>: WAF scan protection - match field enumeration.</li>
         * <li><strong>waf:phase:http_managed:actions</strong>: WAF managed rules - action enumeration.</li>
         * <li><strong>waf:phase:http_managed:group:reference:ids</strong>: WAF managed rules - referenced rule group enumeration.</li>
         * <li><strong>waf:phase:http_ratelimit:actions</strong>: WAF rate limiting - action enumeration.</li>
         * <li><strong>waf:phase:http_ratelimit:ttls</strong>: WAF rate limiting - duration enumeration.</li>
         * <li><strong>waf:phase:http_ratelimit:intervals</strong>: WAF rate limiting - statistical duration.</li>
         * <li><strong>waf:phase:http_ratelimit:http_ratelimit:characteristic:fields</strong>: WAF rate limiting - control type rule - match feature enumeration.</li>
         * <li><strong>waf:phase:http_ratelimit:match:symbols</strong>: WAF rate limiting rule phase match symbol enumeration.</li>
         * <li><strong>waf:phase:http_ratelimit:match:fields</strong>: WAF rate limiting rule phase match field enumeration.</li>
         * <li><strong>waf:phase:http_custom:actions</strong>: WAF custom rule phase action enumeration.</li>
         * <li><strong>waf:phase:http_custom:match:symbols</strong>: WAF custom rule phase match symbol enumeration.</li>
         * <li><strong>waf:phase:http_custom:match:fields</strong>: WAF custom rule phase match fields.</li>
         * <li><strong>waitingroom|wr_queueing_method</strong>: Waiting room - queuing method.</li>
         * <li><strong>origin_rules|origin_scheme</strong>: back-to-origin rules - back-to-origin protocol.</li>
         * <li><strong>origin_rules|origin_sni</strong>: back-to-origin rules - back-to-origin SNI.</li>
         * <li><strong>origin_rules|origin_host</strong>: back-to-origin rules - back-to-origin host.</li>
         * <li><strong>fourlayeracceleration</strong>: Layer 4 acceleration.</li>
         * <li><strong>rtlog_service</strong>: Real-time log feature switch.</li>
         * <li><strong>dashboard_traffic</strong>: network traffic analysis value-added capability.</li>
         * <li><strong>custom_name_server</strong>: Custom NS name.</li>
         * <li><strong>waf:phase:http_bot:enable</strong>: WAF bot management switch.</li>
         * <li><strong>waf:phase:http_whitelist:enable</strong>: WAF whitelist switch.</li>
         * <li><strong>instantlog</strong>: Whether instant log is active.</li>
         * <li><strong>waf:phase:http_anti_scan:enable</strong>: WAF scan protection switch.</li>
         * <li><strong>waf:phase:http_managed:group:reference:enable</strong>: WAF managed rules - configure referenced rule group switch.</li>
         * <li><strong>waf:phase:http_managed:enable</strong>: WAF managed rules switch.</li>
         * <li><strong>waf:phase:http_ratelimit:on_hit:enable</strong>: WAF rate limiting - apply to cached requests switch.</li>
         * <li><strong>ddos</strong>: DDoS instance.</li>
         * <li><strong>waf:phase:http_ratelimit:enable</strong>: WAF rate limiting rule phase switch.</li>
         * <li><strong>waf:phase:http_custom:enable</strong>: WAF custom rule phase switch.</li>
         * <li><strong>waf:phase:all:page:reference:enable</strong>: WAF custom response page switch.</li>
         * <li><strong>rules_support_regex</strong>: Whether the rule DPI engine supports regular expression operations.</li>
         * <li><strong>waitingroom_event</strong>: Waiting room - scheduled events.</li>
         * <li><strong>waitingroom_rule</strong>: Waiting room - bypass waiting room.</li>
         * <li><strong>waitingroom|wr_json_response</strong>: Waiting room - enable JSON response.</li>
         * <li><strong>waitingroom|wr_disable_session_renewal</strong>: Waiting room - disable session renewal.</li>
         * <li><strong>origin_rules|dns_record</strong>: back-to-origin rules - DNS record.</li>
         * <li><strong>managed_transforms|add_client_geolocation_headers</strong>: Whether the real client IP header is active in transformation rules.</li>
         * <li><strong>tiered_cache|regional_enable</strong>: area cache.</li>
         * <li><strong>real_client_ip_header</strong>: Client IP header.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>waf:phase:http_anti_scan:actions</p>
         */
        @NameInMap("QuotaName")
        public String quotaName;

        /**
         * <p>The list of threshold details for the quota.</p>
         */
        @NameInMap("QuotaValueDetail")
        public java.util.List<ListQuotasMinEffectPlanResponseBodyQuotasQuotaValueDetail> quotaValueDetail;

        /**
         * <p>The threshold type of the quota. Valid values:</p>
         * <ul>
         * <li>value: Enumeration type. An enumeration quota has multiple enumeration thresholds. For each enumeration threshold, the system displays whether it is available in the current version. If it is unavailable, the minimum available plan version is displayed.</li>
         * <li>bool: Boolean type. A Boolean quota is abstracted into two enumeration thresholds: true and false. To query whether it is available in the current plan version and the minimum available plan version, you only need to focus on the quota details where the enumeration is true in the quota details list.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>value</p>
         */
        @NameInMap("QuotaValueType")
        public String quotaValueType;

        public static ListQuotasMinEffectPlanResponseBodyQuotas build(java.util.Map<String, ?> map) throws Exception {
            ListQuotasMinEffectPlanResponseBodyQuotas self = new ListQuotasMinEffectPlanResponseBodyQuotas();
            return TeaModel.build(map, self);
        }

        public ListQuotasMinEffectPlanResponseBodyQuotas setQuotaName(String quotaName) {
            this.quotaName = quotaName;
            return this;
        }
        public String getQuotaName() {
            return this.quotaName;
        }

        public ListQuotasMinEffectPlanResponseBodyQuotas setQuotaValueDetail(java.util.List<ListQuotasMinEffectPlanResponseBodyQuotasQuotaValueDetail> quotaValueDetail) {
            this.quotaValueDetail = quotaValueDetail;
            return this;
        }
        public java.util.List<ListQuotasMinEffectPlanResponseBodyQuotasQuotaValueDetail> getQuotaValueDetail() {
            return this.quotaValueDetail;
        }

        public ListQuotasMinEffectPlanResponseBodyQuotas setQuotaValueType(String quotaValueType) {
            this.quotaValueType = quotaValueType;
            return this;
        }
        public String getQuotaValueType() {
            return this.quotaValueType;
        }

    }

}
