// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class FindContainerNetworkConnectShrinkRequest extends TeaModel {
    /**
     * <p>The query type of the element to query. Valid values:</p>
     * <ul>
     * <li><strong>NODE</strong>: Node information.</li>
     * <li><strong>EDGE</strong>: Connection information.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required. If it is not provided, the API returns HTTP 400 with the error code -101.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>EDGE</p>
     */
    @NameInMap("CriteriaType")
    public String criteriaType;

    /**
     * <p>The page number of the page to return. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Long currentPage;

    /**
     * <p>The destination node information, which is used to filter destination nodes.</p>
     * <blockquote>
     * <p>Both <strong>SrcNode</strong> and <strong>DstNode</strong> must be provided. If either parameter is not provided, the API returns HTTP 400 with the error code -101.</p>
     * </blockquote>
     * <blockquote>
     * <p>If <strong>NodeType</strong> is set to <strong>app</strong>, you must provide <strong>ClusterId</strong>, <strong>Namespace</strong>, and <strong>AppName</strong> at the same time. If any of them is missing, the API returns HTTP 500 with the error code -100. If <strong>NodeType</strong> is set to <strong>internet</strong>, specify the nodes by using <strong>NodeIds</strong>.</p>
     * </blockquote>
     */
    @NameInMap("DstNode")
    public String dstNodeShrink;

    /**
     * <p>The end time of the network connectivity. The value is a UNIX timestamp in milliseconds.</p>
     * <blockquote>
     * <p>Both <strong>StartTime</strong> and <strong>EndTime</strong> must be provided, and <strong>StartTime</strong> must be earlier than <strong>EndTime</strong>. The interval between them cannot exceed 7 days. If either parameter is not provided or the requirements are not met, the API returns HTTP 400 with the fault error code -101.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1649260799999</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The maximum number of entries to return on each page during paging in a paged query. Default value: 20. If this parameter is left empty, 20 entries are returned by default.</p>
     * <blockquote>
     * <p>Do not leave this parameter empty.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The source node information, which is used to filter source nodes.</p>
     * <blockquote>
     * <p>Both <strong>SrcNode</strong> and <strong>DstNode</strong> must be provided. If either parameter is not provided, the API returns HTTP 400 with the error code -101.</p>
     * </blockquote>
     * <blockquote>
     * <p>If <strong>NodeType</strong> is set to <strong>app</strong>, you must provide <strong>ClusterId</strong>, <strong>Namespace</strong>, and <strong>AppName</strong> at the same time. If any of them is missing, the API returns HTTP 500 with the error code -100. If <strong>NodeType</strong> is set to <strong>internet</strong>, specify the nodes by using <strong>NodeIds</strong>.</p>
     * </blockquote>
     */
    @NameInMap("SrcNode")
    public String srcNodeShrink;

    /**
     * <p>The start time of the network connectivity. The value is a UNIX timestamp in milliseconds.</p>
     * <blockquote>
     * <p>Both <strong>StartTime</strong> and <strong>EndTime</strong> must be provided, and <strong>StartTime</strong> must be earlier than <strong>EndTime</strong>. The interval between them cannot exceed 7 days. If either parameter is not provided or the requirements are not met, the API returns HTTP 400 with the fault error code -101.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1666886400000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static FindContainerNetworkConnectShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        FindContainerNetworkConnectShrinkRequest self = new FindContainerNetworkConnectShrinkRequest();
        return TeaModel.build(map, self);
    }

    public FindContainerNetworkConnectShrinkRequest setCriteriaType(String criteriaType) {
        this.criteriaType = criteriaType;
        return this;
    }
    public String getCriteriaType() {
        return this.criteriaType;
    }

    public FindContainerNetworkConnectShrinkRequest setCurrentPage(Long currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Long getCurrentPage() {
        return this.currentPage;
    }

    public FindContainerNetworkConnectShrinkRequest setDstNodeShrink(String dstNodeShrink) {
        this.dstNodeShrink = dstNodeShrink;
        return this;
    }
    public String getDstNodeShrink() {
        return this.dstNodeShrink;
    }

    public FindContainerNetworkConnectShrinkRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public FindContainerNetworkConnectShrinkRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public FindContainerNetworkConnectShrinkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public FindContainerNetworkConnectShrinkRequest setSrcNodeShrink(String srcNodeShrink) {
        this.srcNodeShrink = srcNodeShrink;
        return this;
    }
    public String getSrcNodeShrink() {
        return this.srcNodeShrink;
    }

    public FindContainerNetworkConnectShrinkRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
