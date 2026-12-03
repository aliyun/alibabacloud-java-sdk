// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListQuotasMinEffectPlanRequest extends TeaModel {
    /**
     * <p>The plan instance ID. You can obtain the plan instance ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation. Specify at least one of the SiteId and InstanceId parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>esa-site-aug976vv2u4g</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The plan quota names. Separate multiple names with commas (,). Valid values:</p>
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
     * <li><strong>waiting_room|queuing_method</strong>: Waiting room - queuing method.</li>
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
     * <li><strong>waiting_room_event</strong>: Waiting room - scheduled events.</li>
     * <li><strong>waiting_room_rule</strong>: Waiting room - bypass waiting room.</li>
     * <li><strong>waiting_room|json_response</strong>: Waiting room - enable JSON response.</li>
     * <li><strong>waiting_room|disable_session_renewal</strong>: Waiting room - disable session renewal.</li>
     * <li><strong>origin_rules|dns_record</strong>: back-to-origin rules - DNS record.</li>
     * <li><strong>managed_transforms|add_client_geolocation_headers</strong>: Whether the real client IP header is active in transformation rules.</li>
     * <li><strong>tiered_cache|regional_enable</strong>: area cache.</li>
     * <li><strong>real_client_ip_header</strong>: Client IP header.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf:phase:http_anti_scan:actions</p>
     */
    @NameInMap("QuotaNames")
    public String quotaNames;

    /**
     * <p>The site ID. You can obtain the site ID by calling the <a href="~~ListSites~~">ListSites</a> operation. Specify at least one of the SiteId and InstanceId parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>123456****</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static ListQuotasMinEffectPlanRequest build(java.util.Map<String, ?> map) throws Exception {
        ListQuotasMinEffectPlanRequest self = new ListQuotasMinEffectPlanRequest();
        return TeaModel.build(map, self);
    }

    public ListQuotasMinEffectPlanRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListQuotasMinEffectPlanRequest setQuotaNames(String quotaNames) {
        this.quotaNames = quotaNames;
        return this;
    }
    public String getQuotaNames() {
        return this.quotaNames;
    }

    public ListQuotasMinEffectPlanRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

}
