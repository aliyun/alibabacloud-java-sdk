// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListInstancesQuotaRequest extends TeaModel {
    /**
     * <p>The instance IDs. Separate multiple IDs with commas (,). You can obtain the instance IDs by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sp-xcdn-96wblslz****,sp-xcdn-81wblslz****</p>
     */
    @NameInMap("InstanceIds")
    public String instanceIds;

    /**
     * <p>The quota names. Separate multiple names with commas (,). Valid values:</p>
     * <ul>
     * <li><strong>waf:phase:http_anti_scan:actions</strong>: Action enumeration for WAF scan protection.</li>
     * <li><strong>waf:phase:http_bot:actions</strong>: Action enumeration for WAF bot management.</li>
     * <li><strong>waf:phase:http_bot:http_custom_cc_dev:characteristic:fields</strong>: Statistical object enumeration for custom device rate limiting in WAF bot management.</li>
     * <li><strong>waf:phase:http_bot:http_custom_cc_ip:characteristic:fields</strong>: Statistical object enumeration for custom IP rate limiting in WAF bot management.</li>
     * <li><strong><strong>waf:phase:http_bot:match:symbols</strong></strong>: Match operator enumeration for WAF bot management.</li>
     * <li><strong>waf:phase:http_bot:http_custom_cc:characteristic:fields</strong>: Statistical object enumeration for custom session rate limiting in WAF bot management.</li>
     * <li><strong>waf:phase:http_bot:match:fields</strong>: Match field enumeration for WAF bot management.</li>
     * <li><strong>waf:phase:http_whitelist:match:symbols</strong>: Match operator enumeration for the WAF whitelist.</li>
     * <li><strong>waf:phase:http_whitelist:match:fields</strong>: Match field enumeration for the WAF whitelist.</li>
     * <li><strong>waf:phase:http_anti_scan:http_directory_traversal:characteristic:fields</strong>: Statistical object enumeration for folder traverse blocking in WAF scan protection.</li>
     * <li><strong>waf:phase:http_anti_scan:http_high_frequency:characteristic:fields</strong>: Statistical object enumeration for high-frequency scan blocking in WAF scan protection.</li>
     * <li><strong>waf:phase:http_anti_scan:match:symbols</strong>: Match operator enumeration for WAF scan protection.</li>
     * <li><strong>waf:phase:http_anti_scan:match:fields</strong>: Match field enumeration for WAF scan protection.</li>
     * <li><strong>waf:phase:http_managed:actions</strong>: Action enumeration for WAF managed rules.</li>
     * <li><strong>waf:phase:http_managed:group:reference:ids</strong>: Referenced rule group enumeration for WAF managed rules.</li>
     * <li><strong>waf:phase:http_ratelimit:actions</strong>: Action enumeration for WAF rate limiting.</li>
     * <li><strong>waf:phase:http_ratelimit:ttls</strong>: Duration enumeration for WAF rate limiting.</li>
     * <li><strong>waf:phase:http_ratelimit:intervals</strong>: Statistical duration for WAF rate limiting.</li>
     * <li><strong>waf:phase:http_ratelimit:http_ratelimit:characteristic:fields</strong>: Match feature enumeration for WAF rate limiting rules.</li>
     * <li><strong>waf:phase:http_ratelimit:match:symbols</strong>: Match operator enumeration for WAF rate limiting rules.</li>
     * <li><strong>waf:phase:http_ratelimit:match:fields</strong>: Match field enumeration for WAF rate limiting rules.</li>
     * <li><strong>waf:phase:http_custom:actions</strong>: Action enumeration for WAF custom rules.</li>
     * <li><strong>waf:phase:http_custom:match:symbols</strong>: Match operator enumeration for WAF custom rules.</li>
     * <li><strong>waf:phase:http_custom:match:fields</strong>: Match fields for WAF custom rules.</li>
     * <li><strong>waiting_roomqueuing_method</strong>: Queuing method for the waiting room.</li>
     * <li><strong>origin_rulesorigin_scheme</strong>: Back-to-origin protocol for origin rules.</li>
     * <li><strong>origin_rulesorigin_sni</strong>: Back-to-origin SNI for origin rules.</li>
     * <li><strong>origin_rulesorigin_host</strong>: Back-to-origin host for origin rules.</li>
     * <li><strong>fourlayeracceleration</strong>: Layer 4 acceleration.</li>
     * <li><strong>rtlog_service</strong>: Real-time log feature switch.</li>
     * <li><strong>dashboard_traffic</strong>: Value-added capability for network traffic analysis.</li>
     * <li><strong>custom_name_server</strong>: Custom NS name.</li>
     * <li><strong>waf:phase:http_bot:enable</strong>: WAF bot management switch.</li>
     * <li><strong>waf:phase:http_whitelist:enable</strong>: WAF whitelist switch.</li>
     * <li><strong>instantlog</strong>: Whether instant logs are active.</li>
     * <li><strong>waf:phase:http_anti_scan:enable</strong>: WAF scan protection switch.</li>
     * <li><strong>waf:phase:http_managed:group:reference:enable</strong>: Switch for configuring referenced rule groups in WAF managed rules.</li>
     * <li><strong>waf:phase:http_managed:enable</strong>: WAF managed rules switch.</li>
     * <li><strong>waf:phase:http_ratelimit:on_hit:enable</strong>: Switch for applying WAF rate limiting to cached requests.</li>
     * <li><strong>ddos</strong>: DDoS instance.</li>
     * <li><strong>waf:phase:http_ratelimit:enable</strong>: WAF rate limiting rule switch.</li>
     * <li><strong>waf:phase:http_custom:enable</strong>: WAF custom rule switch.</li>
     * <li><strong>waf:phase:all:page:reference:enable</strong>: WAF custom response page switch.</li>
     * <li><strong>rules_support_regex</strong>: Whether the rule DPI engine supports regular expression operations.</li>
     * <li><strong>waiting_room_event</strong>: Scheduled events for the waiting room.</li>
     * <li><strong>waiting_room_rule</strong>: Bypass waiting room.</li>
     * <li><strong>waiting_roomjson_response</strong>: Enable JSON response for the waiting room.</li>
     * <li><strong>waiting_roomdisable_session_renewal</strong>: Disable session renewal for the waiting room.</li>
     * <li><strong>origin_rulesdns_record</strong>: DNS record for origin rules.</li>
     * <li><strong>managed_transformsadd_client_geolocation_headers</strong>: Whether the real client IP header is active in transformation rules.</li>
     * <li><strong>tiered_cacheregional_enable</strong>: Area cache.</li>
     * <li><strong>real_client_ip_header</strong>: Client IP header.</li>
     * <li><strong>data_timerange</strong>: Data query time in minutes.</li>
     * <li><strong>cache_rulesedge_cache_ttl</strong>: Edge node TTL for cache rules.</li>
     * <li><strong>cache_rulesbrowser_cache_ttl</strong>: Browser TTL for cache rules.</li>
     * <li><strong>fourLayerRecordCount</strong>: Record count limit for Layer 4 acceleration.</li>
     * <li><strong>waitingroomRuleCount</strong>: Number of rules that can be associated with a single waitingRoomId.</li>
     * <li><strong>waitingroomEventCount</strong>: Number of events that can be associated with a single waitingRoomId.</li>
     * <li><strong>waitingroom_custom_pathhost</strong>: Hostname and path for the waiting room.</li>
     * <li><strong>er_routers</strong>: Function routing.</li>
     * <li><strong>cache_rulesrule_quota</strong>: Cache rules.</li>
     * <li><strong>configuration_rulesrule_quota</strong>: Configuration rules.</li>
     * <li><strong>redirect_rulesrule_quota</strong>: Redirect rules.</li>
     * <li><strong>compression_rulesrule_quota</strong>: Compression rules.</li>
     * <li><strong>origin_rulesrule_quota</strong>: Origin rules.</li>
     * <li><strong>waf:phase:http_bot:rulesets_per_instance:less_than_or_equal</strong>: Maximum number of rule groups per instance in WAF bot management.</li>
     * <li><strong>waf:phase:http_whitelist:rules_per_instance:less_than_or_equal</strong>: Maximum number of rules per instance in the WAF whitelist.</li>
     * <li><strong>rtlog_quota</strong>: Quota for the number of real-time log push tasks.</li>
     * <li><strong>waf:phase:http_anti_scan:rulesets_per_instance:less_than_or_equal</strong>: Maximum number of rule groups per instance in WAF scan protection.</li>
     * <li><strong>ddos_instance</strong>: Number of DDoS instances.</li>
     * <li><strong>waf:phase:http_ratelimit:rules_per_instance:less_than_or_equal</strong>: Maximum number of WAF rate limiting rules.</li>
     * <li><strong>waf:phase:http_custom:rules_per_instance:less_than_or_equal</strong>: Maximum number of rules per instance for WAF custom rules.</li>
     * <li><strong>ruleNestedConditionalCount</strong>: Nesting level of rules.</li>
     * <li><strong>waiting_room</strong>: Waiting room.</li>
     * <li><strong>transition_rule</strong>: Transformation rules.</li>
     * <li><strong>customHttpCert</strong>: Number of custom certificates.</li>
     * <li><strong>free_cert</strong>: Number of free certificates.</li>
     * <li><strong>preload</strong>: Prefetch.</li>
     * <li><strong>refresh_cache_tag</strong>: Refresh by cache tag.</li>
     * <li><strong>refresh_ignore_param</strong>: Refresh without parameters.</li>
     * <li><strong>refresh_directory</strong>: Refresh by folder.</li>
     * <li><strong>refresh_hostname</strong>: Refresh by hostname.</li>
     * <li><strong>refresh_all</strong>: Purge all caches.</li>
     * <li><strong>refresh_file</strong>: URL refresh.</li>
     * <li><strong>wildcard</strong>: Number of wildcard domain names.</li>
     * <li><strong>recordCount</strong>: Number of Layer 7 records.</li>
     * <li><strong>siteCount</strong>: Number of sites.</li>
     * <li><strong>httpsrule_quota</strong>: Number of SSL/TLS rules.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf:phase:http_anti_scan:actions, waf:phase:http_bot:actions, siteCount</p>
     */
    @NameInMap("QuotaName")
    public String quotaName;

    public static ListInstancesQuotaRequest build(java.util.Map<String, ?> map) throws Exception {
        ListInstancesQuotaRequest self = new ListInstancesQuotaRequest();
        return TeaModel.build(map, self);
    }

    public ListInstancesQuotaRequest setInstanceIds(String instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public String getInstanceIds() {
        return this.instanceIds;
    }

    public ListInstancesQuotaRequest setQuotaName(String quotaName) {
        this.quotaName = quotaName;
        return this;
    }
    public String getQuotaName() {
        return this.quotaName;
    }

}
