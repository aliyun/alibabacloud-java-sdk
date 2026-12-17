// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class DescribeChangeLogsRequest extends TeaModel {
    /**
     * <p>The end time (UNIX timestamp).</p>
     * 
     * <strong>example:</strong>
     * <p>2516779348000</p>
     */
    @NameInMap("EndTimestamp")
    public Long endTimestamp;

    /**
     * <p>The log type to retrieve. Valid values:</p>
     * <ul>
     * <li><strong>PV_ZONE</strong>: Operation logs for built-in authoritative zones.</li>
     * <li><strong>PV_RECORD</strong>: Operation logs for DNS records.</li>
     * <li><strong>RESOLVER_RULE</strong>: Operation logs for forwarding rules.</li>
     * <li><strong>CUSTOM_LINE</strong>: Operation logs for custom lines.</li>
     * <li><strong>RESOLVER_ENDPOINT</strong>: Operation logs for outbound endpoints.</li>
     * <li><strong>INBOUND_ENDPOINT</strong>: Operation logs for inbound endpoints.</li>
     * <li><strong>CACHE_RESERVE_DOMAIN</strong>: Operation logs for cache-reserved domain names.</li>
     * </ul>
     * <blockquote>
     * <p>Other values are ignored, and logs of all types are retrieved.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>PV_ZONE</p>
     */
    @NameInMap("EntityType")
    public String entityType;

    /**
     * <p>The keyword, such as an action or content. Fuzzy match is supported and is case-insensitive.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>The language of the response. Valid values:</p>
     * <ul>
     * <li><p>zh: Chinese.</p>
     * </li>
     * <li><p>en: English.</p>
     * </li>
     * </ul>
     * <p>Default value: en.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The page number for a paged query. The starting value is 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page for a paged query. Maximum value: 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The start time (UNIX timestamp).</p>
     * 
     * <strong>example:</strong>
     * <p>1516779348000</p>
     */
    @NameInMap("StartTimestamp")
    public Long startTimestamp;

    /**
     * <p>The IP address of the user.</p>
     * 
     * <strong>example:</strong>
     * <p>192.0.XX.XX</p>
     */
    @NameInMap("UserClientIp")
    public String userClientIp;

    /**
     * <p>The zone ID. </p>
     * <ul>
     * <li>If ZoneId is not empty, the change logs of DNS records for the specified zone are retrieved.<br></li>
     * <li>If ZoneId is empty, the operation logs for all zones and the change logs of DNS records for all zones under the current account are retrieved.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>df2d03865266bd9842306db586d3****</p>
     */
    @NameInMap("ZoneId")
    public String zoneId;

    public static DescribeChangeLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeChangeLogsRequest self = new DescribeChangeLogsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeChangeLogsRequest setEndTimestamp(Long endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }
    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public DescribeChangeLogsRequest setEntityType(String entityType) {
        this.entityType = entityType;
        return this;
    }
    public String getEntityType() {
        return this.entityType;
    }

    public DescribeChangeLogsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public DescribeChangeLogsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeChangeLogsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeChangeLogsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeChangeLogsRequest setStartTimestamp(Long startTimestamp) {
        this.startTimestamp = startTimestamp;
        return this;
    }
    public Long getStartTimestamp() {
        return this.startTimestamp;
    }

    public DescribeChangeLogsRequest setUserClientIp(String userClientIp) {
        this.userClientIp = userClientIp;
        return this;
    }
    public String getUserClientIp() {
        return this.userClientIp;
    }

    public DescribeChangeLogsRequest setZoneId(String zoneId) {
        this.zoneId = zoneId;
        return this;
    }
    public String getZoneId() {
        return this.zoneId;
    }

}
