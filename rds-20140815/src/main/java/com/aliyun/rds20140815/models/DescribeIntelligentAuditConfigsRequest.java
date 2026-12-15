// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeIntelligentAuditConfigsRequest extends TeaModel {
    /**
     * <p>The configuration status filter for discovery mode. If this parameter is not specified, the server processes it as ACTIVE by default.</p>
     * 
     * <strong>example:</strong>
     * <p>ACTIVE</p>
     */
    @NameInMap("AuditStatus")
    public String auditStatus;

    /**
     * <p>The list of instance IDs. Separate multiple IDs with commas. You can specify up to 100 instance IDs. If this parameter is left empty, the system discovers the instances for which SQL analysis is enabled in the current region under the current account.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-uf6wjk5xxxxxxx,rm-bp1xxxxxxx</p>
     */
    @NameInMap("DBInstanceNames")
    public String DBInstanceNames;

    /**
     * <p>The maximum number of instances per page in discovery mode. If this parameter is not specified, the server processes it as 100 by default. The maximum value is 500.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor for discovery mode. Do not specify this parameter in the first request. For subsequent requests, pass the NextToken value returned in the response.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-token-from-previous-response</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The region ID. This parameter is required in discovery mode and recommended in specified instance mode.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static DescribeIntelligentAuditConfigsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeIntelligentAuditConfigsRequest self = new DescribeIntelligentAuditConfigsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeIntelligentAuditConfigsRequest setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
        return this;
    }
    public String getAuditStatus() {
        return this.auditStatus;
    }

    public DescribeIntelligentAuditConfigsRequest setDBInstanceNames(String DBInstanceNames) {
        this.DBInstanceNames = DBInstanceNames;
        return this;
    }
    public String getDBInstanceNames() {
        return this.DBInstanceNames;
    }

    public DescribeIntelligentAuditConfigsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeIntelligentAuditConfigsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeIntelligentAuditConfigsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
