// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wss20211221.models;

import com.aliyun.tea.*;

public class DescribeAICallDetailsRequest extends TeaModel {
    /**
     * <p>The business edition. Valid values:</p>
     * <ul>
     * <li>ENTERPRISE or 1: Enterprise Edition.</li>
     * <li>BUSINESS or 20: Business Edition.
     * If this parameter is not specified, the default value is Enterprise Edition.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BizType")
    public String bizType;

    /**
     * <p>The end time of the query, exclusive. Specify the time in the ISO 8601 standard with a time zone, accurate to seconds. The default value is the current time. The time must be later than StartTime and cannot be later than the current time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-06T00:00:00+08:00</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The region for AI gateway logs. Supported regions include cn-shanghai (Shanghai), cn-hongkong (Hong Kong), ap-southeast-1 (Singapore), and us-east-1 (US East). The cn-hangzhou region is supported for compatibility, and queries are routed in the same way as cn-shanghai. If this parameter is not specified, the default value is cn-shanghai for the China site and ap-southeast-1 for the international site.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("GatewayRegion")
    public String gatewayRegion;

    /**
     * <p>The ID of the requested model during the invocation for exact match. Fuzzy match is not supported. This ID may be different from the actual executed model Model returned in the response. If this parameter is not specified or is left empty, no filtering is performed. The value can be up to 128 characters in length and cannot contain control characters or vertical bars.</p>
     * 
     * <strong>example:</strong>
     * <p>example-model</p>
     */
    @NameInMap("ModelId")
    public String modelId;

    /**
     * <p>The page number. Pages start from 1. Default value: 1. The product of PageNumber and PageSize cannot exceed 1,000,000.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Valid values: 1 to 50. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The model invocation request ID for exact match. This ID is different from the RequestId of the current API operation. If this parameter is not specified or is left empty, no filtering is performed. The value can be up to 128 characters in length and cannot contain control characters or vertical bars. This filter condition is combined with other filter conditions by using the AND operator.</p>
     * 
     * <strong>example:</strong>
     * <p>model-call-example-001</p>
     */
    @NameInMap("SearchRequestId")
    public String searchRequestId;

    /**
     * <p>The start time of the query, inclusive. Specify the time in the ISO 8601 format with a time zone, accurate to seconds. The default value is 00:00:00 of the current day in UTC+8. The time cannot be earlier than three calendar months before the current time, and the query time range cannot exceed 30 days.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-05T00:00:00+08:00</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The list of user IDs. You can specify up to 50 user IDs. If this parameter is not specified or an empty array is passed, no filtering is performed. The user IDs in the list are combined by using the OR operator, and this condition is combined with other filter conditions by using the AND operator.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;wy-example-001&quot;]</p>
     */
    @NameInMap("WyIds")
    public java.util.List<String> wyIds;

    public static DescribeAICallDetailsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAICallDetailsRequest self = new DescribeAICallDetailsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAICallDetailsRequest setBizType(String bizType) {
        this.bizType = bizType;
        return this;
    }
    public String getBizType() {
        return this.bizType;
    }

    public DescribeAICallDetailsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public DescribeAICallDetailsRequest setGatewayRegion(String gatewayRegion) {
        this.gatewayRegion = gatewayRegion;
        return this;
    }
    public String getGatewayRegion() {
        return this.gatewayRegion;
    }

    public DescribeAICallDetailsRequest setModelId(String modelId) {
        this.modelId = modelId;
        return this;
    }
    public String getModelId() {
        return this.modelId;
    }

    public DescribeAICallDetailsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeAICallDetailsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeAICallDetailsRequest setSearchRequestId(String searchRequestId) {
        this.searchRequestId = searchRequestId;
        return this;
    }
    public String getSearchRequestId() {
        return this.searchRequestId;
    }

    public DescribeAICallDetailsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public DescribeAICallDetailsRequest setWyIds(java.util.List<String> wyIds) {
        this.wyIds = wyIds;
        return this;
    }
    public java.util.List<String> getWyIds() {
        return this.wyIds;
    }

}
