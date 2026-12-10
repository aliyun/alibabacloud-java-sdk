// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class GetVbrFlowTopNShrinkRequest extends TeaModel {
    /**
     * <p>The IDs of the member accounts.</p>
     */
    @NameInMap("AccountIds")
    public String accountIdsShrink;

    /**
     * <p>The ID of the CEN connection.</p>
     * 
     * <strong>example:</strong>
     * <p>tr-attach-dnv870gmqzmb5u****</p>
     */
    @NameInMap("AttachmentId")
    public String attachmentId;

    /**
     * <p>The start time of the query. The value is a UNIX timestamp in milliseconds. You can query data within a maximum time span of 24 hours.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1638239092000</p>
     */
    @NameInMap("BeginTime")
    public Long beginTime;

    /**
     * <p>The CEN instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cen-ia8kw1zjv4hyal****</p>
     */
    @NameInMap("CenId")
    public String cenId;

    /**
     * <p>The cloud IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>112.74.XX.XX</p>
     */
    @NameInMap("CloudIp")
    public String cloudIp;

    /**
     * <p>The cloud port number.</p>
     * <blockquote>
     * <p>You only need to configure this parameter when <strong>GroupBy</strong> is set to <strong>CloudPort</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>443</p>
     */
    @NameInMap("CloudPort")
    public String cloudPort;

    /**
     * <p>The traffic direction for the current region or IP address. Valid values:</p>
     * <ul>
     * <li><strong>in</strong>: Traffic from the data center to Alibaba Cloud.</li>
     * <li><strong>out</strong>: Traffic from Alibaba Cloud to the data center.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>in</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The end time of the query. The value is a UNIX timestamp in milliseconds. You can query data within a maximum time span of 24 hours.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1638239093000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The dimension for ranking hybrid cloud traffic. This parameter is case-sensitive. Valid values:</p>
     * <ul>
     * <li><strong>1Tuple</strong>: Queries the ranking by Cloud Enterprise Network (CEN), connection, Virtual Border Router (VBR), and IP address dimensions in hybrid cloud traffic.</li>
     * <li><strong>2Tuple</strong>: Queries the ranking by the source and destination IP address dimensions in hybrid cloud traffic.</li>
     * <li><strong>5Tuple</strong>: Queries the ranking by the source and destination IP addresses, source and destination ports, and protocol dimensions in hybrid cloud traffic.</li>
     * <li><strong>CloudPort</strong>: Queries the ranking by the cloud port dimension in hybrid cloud traffic.</li>
     * <li><strong>OtherPort</strong>: Queries the ranking by the data center port dimension in hybrid cloud traffic.</li>
     * <li><strong>Protocol</strong>: Queries the ranking by the protocol dimension in hybrid cloud traffic.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1Tuple</p>
     */
    @NameInMap("GroupBy")
    public String groupBy;

    /**
     * <p>The metric used to sort the data. Default value: <strong>Bytes</strong>, which indicates that the data is sorted by traffic volume.</p>
     * 
     * <strong>example:</strong>
     * <p>Bytes</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The data center IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>122.112.XX.XX</p>
     */
    @NameInMap("OtherIp")
    public String otherIp;

    /**
     * <p>The data center port number.</p>
     * <blockquote>
     * <p>You only need to configure this parameter when <strong>GroupBy</strong> is set to <strong>OtherPort</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>40002</p>
     */
    @NameInMap("OtherPort")
    public String otherPort;

    /**
     * <p>The protocol number. Common protocol numbers include: 1 (ICMP), 4 (IP), 6 (TCP), 17 (UDP), and 41 (IPv6).</p>
     * <blockquote>
     * <p>All protocols are supported. You only need to configure this parameter when <strong>GroupBy</strong> is set to <strong>5Tuple</strong> or <strong>Protocol</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("Protocol")
    public String protocol;

    /**
     * <p>The cloud region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li><strong>desc</strong>: Descending order.</li>
     * <li><strong>asc</strong>: Ascending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("Sort")
    public String sort;

    /**
     * <p>The number of top-ranked entries to display. Default value: <strong>10</strong>, which indicates that the top 10 entries are displayed. Maximum value: <strong>100</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TopN")
    public Integer topN;

    /**
     * <p>Specifies whether to use the multi-account management feature. Default value: <strong>false</strong>, which indicates that the feature is not used. </p>
     * <blockquote>
     * <p>The multi-account management feature is disabled by default. To use this feature, contact your account manager to apply for permissions.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("UseMultiAccount")
    public Boolean useMultiAccount;

    /**
     * <p>The VBR instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>vbr-k1atj46citwuek42j****</p>
     */
    @NameInMap("VirtualBorderRouterId")
    public String virtualBorderRouterId;

    public static GetVbrFlowTopNShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetVbrFlowTopNShrinkRequest self = new GetVbrFlowTopNShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetVbrFlowTopNShrinkRequest setAccountIdsShrink(String accountIdsShrink) {
        this.accountIdsShrink = accountIdsShrink;
        return this;
    }
    public String getAccountIdsShrink() {
        return this.accountIdsShrink;
    }

    public GetVbrFlowTopNShrinkRequest setAttachmentId(String attachmentId) {
        this.attachmentId = attachmentId;
        return this;
    }
    public String getAttachmentId() {
        return this.attachmentId;
    }

    public GetVbrFlowTopNShrinkRequest setBeginTime(Long beginTime) {
        this.beginTime = beginTime;
        return this;
    }
    public Long getBeginTime() {
        return this.beginTime;
    }

    public GetVbrFlowTopNShrinkRequest setCenId(String cenId) {
        this.cenId = cenId;
        return this;
    }
    public String getCenId() {
        return this.cenId;
    }

    public GetVbrFlowTopNShrinkRequest setCloudIp(String cloudIp) {
        this.cloudIp = cloudIp;
        return this;
    }
    public String getCloudIp() {
        return this.cloudIp;
    }

    public GetVbrFlowTopNShrinkRequest setCloudPort(String cloudPort) {
        this.cloudPort = cloudPort;
        return this;
    }
    public String getCloudPort() {
        return this.cloudPort;
    }

    public GetVbrFlowTopNShrinkRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public GetVbrFlowTopNShrinkRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GetVbrFlowTopNShrinkRequest setGroupBy(String groupBy) {
        this.groupBy = groupBy;
        return this;
    }
    public String getGroupBy() {
        return this.groupBy;
    }

    public GetVbrFlowTopNShrinkRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public GetVbrFlowTopNShrinkRequest setOtherIp(String otherIp) {
        this.otherIp = otherIp;
        return this;
    }
    public String getOtherIp() {
        return this.otherIp;
    }

    public GetVbrFlowTopNShrinkRequest setOtherPort(String otherPort) {
        this.otherPort = otherPort;
        return this;
    }
    public String getOtherPort() {
        return this.otherPort;
    }

    public GetVbrFlowTopNShrinkRequest setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }
    public String getProtocol() {
        return this.protocol;
    }

    public GetVbrFlowTopNShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetVbrFlowTopNShrinkRequest setSort(String sort) {
        this.sort = sort;
        return this;
    }
    public String getSort() {
        return this.sort;
    }

    public GetVbrFlowTopNShrinkRequest setTopN(Integer topN) {
        this.topN = topN;
        return this;
    }
    public Integer getTopN() {
        return this.topN;
    }

    public GetVbrFlowTopNShrinkRequest setUseMultiAccount(Boolean useMultiAccount) {
        this.useMultiAccount = useMultiAccount;
        return this;
    }
    public Boolean getUseMultiAccount() {
        return this.useMultiAccount;
    }

    public GetVbrFlowTopNShrinkRequest setVirtualBorderRouterId(String virtualBorderRouterId) {
        this.virtualBorderRouterId = virtualBorderRouterId;
        return this;
    }
    public String getVirtualBorderRouterId() {
        return this.virtualBorderRouterId;
    }

}
