// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cbn20170912.models;

import com.aliyun.tea.*;

public class ModifyCenRouteMapRequest extends TeaModel {
    /**
     * <p>The match mode of the AS path list. Valid values:</p>
     * <ul>
     * <li><p><strong>Include</strong>: fuzzy match. A route matches the condition if the AS path in the match condition overlaps with the AS path of the evaluated route. </p>
     * </li>
     * <li><p><strong>Complete</strong>: exact match. A route matches the condition only if the AS path in the match condition is exactly the same as the AS path of the evaluated route.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Include</p>
     */
    @NameInMap("AsPathMatchMode")
    public String asPathMatchMode;

    /**
     * <p>The Cloud Enterprise Network (CEN) instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cen-7qthudw0ll6jmc****</p>
     */
    @NameInMap("CenId")
    public String cenId;

    /**
     * <p>The ID of the region where the route map is applied.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/132080.html">DescribeChildInstanceRegions</a> operation to query region IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("CenRegionId")
    public String cenRegionId;

    /**
     * <p>The match mode of the prefix list. Valid values:</p>
     * <ul>
     * <li><strong>Include</strong>: fuzzy match. A route matches the condition if the route prefix in the match condition contains the route prefix of the evaluated route.</li>
     * </ul>
     * <p> For example, if the match condition specifies 10.10.0.0/16, a route with the prefix 10.10.1.0/24 matches the condition.</p>
     * <ul>
     * <li><strong>Complete</strong>: exact match. A route matches the condition only if the route prefix in the match condition is exactly the same as the route prefix of the evaluated route.</li>
     * </ul>
     * <p> For example, if the match condition specifies 10.10.0.0/16, only a route with the prefix 10.10.0.0/16 matches the condition.</p>
     * 
     * <strong>example:</strong>
     * <p>Include</p>
     */
    @NameInMap("CidrMatchMode")
    public String cidrMatchMode;

    /**
     * <p>The match mode of the community. Valid values:</p>
     * <ul>
     * <li><p><strong>Include</strong>: fuzzy match. A route matches the condition if the community in the match condition overlaps with the community of the evaluated route. </p>
     * </li>
     * <li><p><strong>Complete</strong>: exact match. A route matches the condition only if the community in the match condition is exactly the same as the community of the evaluated route.</p>
     * </li>
     * <li><p><strong>Contain</strong>: inclusive match. A route matches the condition only if the community of the evaluated route contains all communities specified in the match condition.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Include</p>
     */
    @NameInMap("CommunityMatchMode")
    public String communityMatchMode;

    /**
     * <p>The action that is performed on the community of a route that meets the match conditions. Valid values:</p>
     * <ul>
     * <li><p><strong>Additive</strong>: adds a community to the route.</p>
     * </li>
     * <li><p><strong>Replace</strong>: replaces the existing community of the route.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Additive</p>
     */
    @NameInMap("CommunityOperateMode")
    public String communityOperateMode;

    /**
     * <p>The description of the route map.</p>
     * <p>The description can be empty or 1 to 256 characters in length. It cannot start with <code>http://</code> or <code>https://</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>desctest</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The types of the destination instances to be matched. Valid values:</p>
     * <ul>
     * <li><p><strong>VPC</strong>: VPC</p>
     * </li>
     * <li><p><strong>VBR</strong>: VBR</p>
     * </li>
     * <li><p><strong>CCN</strong>: CCN</p>
     * </li>
     * <li><p><strong>VPN</strong>: IPsec-VPN connection</p>
     * <blockquote>
     * <p>If an IPsec-VPN connection or SSL server is associated with a VPN gateway, and the VPN gateway is connected to a transit router through its associated VPC, this parameter does not take effect. This parameter takes effect only when an IPsec-VPN connection is directly associated with a transit router.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <p>The destination instance type list takes effect only when the transmission direction of the route map is set to outbound from the regional gateway and the destination instances are deployed in the local region.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;VPC&quot;]</p>
     */
    @NameInMap("DestinationChildInstanceTypes")
    public java.util.List<String> destinationChildInstanceTypes;

    /**
     * <p>The prefix list to be matched.</p>
     * <p>The CIDR blocks in the prefix list must be in CIDR format. You can enter up to 64 CIDR blocks.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;10.10.10.0/24&quot;]</p>
     */
    @NameInMap("DestinationCidrBlocks")
    public java.util.List<String> destinationCidrBlocks;

    /**
     * <p>The IDs of the destination instances to be matched. You can enter the IDs of the following types of instances:</p>
     * <ul>
     * <li>Virtual private cloud (VPC)</li>
     * <li>Virtual border router (VBR)</li>
     * <li>Cloud Connect Network (CCN)</li>
     * <li>Smart Access Gateway (SAG)</li>
     * <li>IPsec-VPN connection</li>
     * </ul>
     * <p>You can enter up to 64 instance IDs.</p>
     * <blockquote>
     * <p>The destination instance ID list takes effect only when the transmission direction of the route map is set to outbound from the regional gateway and the destination instances are deployed in the local region.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[&quot;vpc-avcdsg34ds****&quot;]</p>
     */
    @NameInMap("DestinationInstanceIds")
    public java.util.List<String> destinationInstanceIds;

    /**
     * <p>Specifies whether to enable the reverse match mode for the destination instance ID list. Valid values:</p>
     * <ul>
     * <li><p><strong>false</strong> (default): disables the reverse match mode. A route matches the condition if its destination instance ID is in the <strong>DestinationInstanceIds.N</strong> list.</p>
     * </li>
     * <li><p><strong>true</strong>: enables the reverse match mode. A route matches the condition if its destination instance ID is not in the <strong>DestinationInstanceIds.N</strong> list.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DestinationInstanceIdsReverseMatch")
    public Boolean destinationInstanceIdsReverseMatch;

    /**
     * <p>The IDs of the destination regions to be matched. You can enter up to 64 region IDs.</p>
     */
    @NameInMap("DestinationRegionIds")
    public java.util.List<String> destinationRegionIds;

    /**
     * <p>The IDs of the destination route tables to be matched. You can enter up to 64 route table IDs.</p>
     * <blockquote>
     * <p>The destination route table ID list takes effect only when the transmission direction of the route map is set to outbound from the regional gateway and the destination route tables belong to network instances in the local region.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[&quot;vtb-adfg53c322v****&quot;]</p>
     */
    @NameInMap("DestinationRouteTableIds")
    public java.util.List<String> destinationRouteTableIds;

    /**
     * <p>The action that is performed when a route meets all match conditions. Valid values:</p>
     * <ul>
     * <li><p><strong>Permit</strong>: Permits the matched route.</p>
     * </li>
     * <li><p><strong>Deny</strong>: Denies the matched route.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Permit</p>
     */
    @NameInMap("MapResult")
    public String mapResult;

    /**
     * <p>The IP address family of the route to be matched. Valid values:</p>
     * <ul>
     * <li><strong>IPv4</strong>: matches only IPv4 routes.</li>
     * <li><strong>IPv6</strong>: matches only IPv6 routes.</li>
     * </ul>
     * <p>If this parameter is left empty, all types of routes are matched.</p>
     * 
     * <strong>example:</strong>
     * <p>IPv4</p>
     */
    @NameInMap("MatchAddressType")
    public String matchAddressType;

    /**
     * <p>The AS path list to be matched.</p>
     * <blockquote>
     * <p>Only AS SEQUENCE is supported. AS SET, AS CONFED SEQUENCE, and AS CONFED SET are not supported. You can specify only a list of AS numbers. Sets and sublists are not supported.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[65501]</p>
     */
    @NameInMap("MatchAsns")
    public java.util.List<Integer> matchAsns;

    /**
     * <p>The community set to be matched.</p>
     * <p>Each community must be in the <code>n:m</code> format, where <code>n</code> and <code>m</code> are integers from <strong>1</strong> to <strong>65535</strong>. Communities must comply with RFC 1997. Large communities defined in RFC 8092 are not supported.</p>
     * <p>You can enter up to 64 communities.</p>
     * <blockquote>
     * <p>Incorrect community configurations may prevent routes from being advertised to the on-premises data center.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[&quot;65501:1&quot;]</p>
     */
    @NameInMap("MatchCommunitySet")
    public java.util.List<String> matchCommunitySet;

    /**
     * <p>Policy priority of the next route map to be associated.</p>
     * <ul>
     * <li>You can set policy priority of the associated route map only when <strong>MapResult</strong> is set to <strong>Permit</strong>. Only permitted routes are evaluated against the next associated route map.</li>
     * <li>The next route map to be associated must be applied in the same region and transmission direction as the current route map.</li>
     * <li>Policy priority of the next associated route map must be lower (policy priority value must be greater) than that of the current route map.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("NextPriority")
    public Integer nextPriority;

    /**
     * <p>The community set to be operated on.</p>
     * <p>Each community must be in the <code>n:m</code> format, where <code>n</code> and <code>m</code> are integers from <strong>1</strong> to <strong>65535</strong>. Communities must comply with RFC 1997. Large communities defined in RFC 8092 are not supported.</p>
     * <p>You can enter up to 32 communities.</p>
     * <blockquote>
     * <p>Incorrect community configurations may prevent routes from being advertised to the on-premises data center.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[&quot;65501:1&quot;]</p>
     */
    @NameInMap("OperateCommunitySet")
    public java.util.List<String> operateCommunitySet;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The priority of the route. This action is performed when a route meets the match conditions.</p>
     * <p>Valid values: <strong>1</strong> to <strong>100</strong>. The default value is <strong>50</strong>. A smaller value indicates a higher priority.</p>
     * 
     * <strong>example:</strong>
     * <p>22</p>
     */
    @NameInMap("Preference")
    public Integer preference;

    /**
     * <p>The AS path to be prepended when the regional gateway accepts a route or performs a publish route entry.</p>
     * <p>The requirements for prepending an AS path vary based on the application direction of the routing policy:</p>
     * <ul>
     * <li><p>When configuring an additional AS path in the inbound direction to the regional gateway, the match conditions must include the source instance ID list and source region, and the source region must be the same as the region where the routing policy is applied.</p>
     * </li>
     * <li><p>When configuring an additional AS path in the outbound direction from the regional gateway, the match conditions must include the destination instance ID list.</p>
     * </li>
     * </ul>
     * <p>This parameter indicates the operation to execute after the routing passes the match conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>[65501]</p>
     */
    @NameInMap("PrependAsPath")
    public java.util.List<Long> prependAsPath;

    /**
     * <p>The policy priority. Valid values: <strong>1</strong> to <strong>100</strong>. A smaller value indicates a higher priority.</p>
     * <blockquote>
     * <p>The policy priority of each route map applied in the same region and transmission direction must be unique. When the system executes a route map, it starts matching conditional statements from the route map with the smallest policy priority value. Therefore, when specifying the policy priority of a route map, ensure it meets the expected matching order of statements.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Priority")
    public Integer priority;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The ID of the route map.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cenrmap-abcdedfghij****</p>
     */
    @NameInMap("RouteMapId")
    public String routeMapId;

    /**
     * <p>The types of the routes to be matched. Valid values:</p>
     * <ul>
     * <li><p><strong>System</strong>: system route, which is automatically generated by the system.</p>
     * </li>
     * <li><p><strong>Custom</strong>: custom route, which is manually added by users.</p>
     * </li>
     * <li><p><strong>BGP</strong>: BGP route, which is propagated through the BGP routing protocol.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[&quot;System&quot;]</p>
     */
    @NameInMap("RouteTypes")
    public java.util.List<String> routeTypes;

    /**
     * <p>The types of the source instances to be matched. Valid values:</p>
     * <ul>
     * <li><p><strong>VPC</strong>: VPC</p>
     * </li>
     * <li><p><strong>VBR</strong>: border router instance.</p>
     * </li>
     * <li><p><strong>CCN</strong>: CCN</p>
     * </li>
     * <li><p><strong>VPN</strong>: VPN gateway instance or IPsec-VPN connection</p>
     * <ul>
     * <li>If an IPsec-VPN connection or SSL server is attached to a VPN gateway instance, the VPC associated with the VPN gateway instance must be connected to a forward router instance, and the VPN gateway instance must run the BGP dynamic routing protocol for this parameter to take effect.</li>
     * <li>If an IPsec-VPN connection is directly attached to a forward router instance, this parameter takes effect.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[&quot;VPC&quot;]</p>
     */
    @NameInMap("SourceChildInstanceTypes")
    public java.util.List<String> sourceChildInstanceTypes;

    /**
     * <p>The IDs of the source instances to be matched. You can enter the IDs of the following types of instances:</p>
     * <ul>
     * <li>Virtual private cloud (VPC)</li>
     * <li>Virtual border router (VBR)</li>
     * <li>Cloud Connect Network (CCN)</li>
     * <li>Smart Access Gateway (SAG)</li>
     * <li>IPsec-VPN connection</li>
     * </ul>
     * <p>You can enter up to 64 instance IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;vpc-afsfdf5435vcvc****&quot;]</p>
     */
    @NameInMap("SourceInstanceIds")
    public java.util.List<String> sourceInstanceIds;

    /**
     * <p>Specifies whether to enable the reverse match mode for the source instance ID list. Valid values:</p>
     * <ul>
     * <li><p><strong>false</strong> (default): disables the reverse match mode. A route matches the condition if its source instance ID is in the <strong>SourceInstanceIds.N</strong> list.</p>
     * </li>
     * <li><p><strong>true</strong>: enables the reverse match mode. A route matches the condition if its source instance ID is not in the <strong>SourceInstanceIds.N</strong> list.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SourceInstanceIdsReverseMatch")
    public Boolean sourceInstanceIdsReverseMatch;

    /**
     * <p>The IDs of the source regions to be matched. You can enter up to 64 region IDs.</p>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/132080.html">DescribeChildInstanceRegions</a> operation to query region IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;cn-beijing&quot;]</p>
     */
    @NameInMap("SourceRegionIds")
    public java.util.List<String> sourceRegionIds;

    /**
     * <p>The IDs of the source route tables to be matched. You can enter up to 64 route table IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;vtb-acdbvtbr342cd****&quot;]</p>
     */
    @NameInMap("SourceRouteTableIds")
    public java.util.List<String> sourceRouteTableIds;

    public static ModifyCenRouteMapRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyCenRouteMapRequest self = new ModifyCenRouteMapRequest();
        return TeaModel.build(map, self);
    }

    public ModifyCenRouteMapRequest setAsPathMatchMode(String asPathMatchMode) {
        this.asPathMatchMode = asPathMatchMode;
        return this;
    }
    public String getAsPathMatchMode() {
        return this.asPathMatchMode;
    }

    public ModifyCenRouteMapRequest setCenId(String cenId) {
        this.cenId = cenId;
        return this;
    }
    public String getCenId() {
        return this.cenId;
    }

    public ModifyCenRouteMapRequest setCenRegionId(String cenRegionId) {
        this.cenRegionId = cenRegionId;
        return this;
    }
    public String getCenRegionId() {
        return this.cenRegionId;
    }

    public ModifyCenRouteMapRequest setCidrMatchMode(String cidrMatchMode) {
        this.cidrMatchMode = cidrMatchMode;
        return this;
    }
    public String getCidrMatchMode() {
        return this.cidrMatchMode;
    }

    public ModifyCenRouteMapRequest setCommunityMatchMode(String communityMatchMode) {
        this.communityMatchMode = communityMatchMode;
        return this;
    }
    public String getCommunityMatchMode() {
        return this.communityMatchMode;
    }

    public ModifyCenRouteMapRequest setCommunityOperateMode(String communityOperateMode) {
        this.communityOperateMode = communityOperateMode;
        return this;
    }
    public String getCommunityOperateMode() {
        return this.communityOperateMode;
    }

    public ModifyCenRouteMapRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ModifyCenRouteMapRequest setDestinationChildInstanceTypes(java.util.List<String> destinationChildInstanceTypes) {
        this.destinationChildInstanceTypes = destinationChildInstanceTypes;
        return this;
    }
    public java.util.List<String> getDestinationChildInstanceTypes() {
        return this.destinationChildInstanceTypes;
    }

    public ModifyCenRouteMapRequest setDestinationCidrBlocks(java.util.List<String> destinationCidrBlocks) {
        this.destinationCidrBlocks = destinationCidrBlocks;
        return this;
    }
    public java.util.List<String> getDestinationCidrBlocks() {
        return this.destinationCidrBlocks;
    }

    public ModifyCenRouteMapRequest setDestinationInstanceIds(java.util.List<String> destinationInstanceIds) {
        this.destinationInstanceIds = destinationInstanceIds;
        return this;
    }
    public java.util.List<String> getDestinationInstanceIds() {
        return this.destinationInstanceIds;
    }

    public ModifyCenRouteMapRequest setDestinationInstanceIdsReverseMatch(Boolean destinationInstanceIdsReverseMatch) {
        this.destinationInstanceIdsReverseMatch = destinationInstanceIdsReverseMatch;
        return this;
    }
    public Boolean getDestinationInstanceIdsReverseMatch() {
        return this.destinationInstanceIdsReverseMatch;
    }

    public ModifyCenRouteMapRequest setDestinationRegionIds(java.util.List<String> destinationRegionIds) {
        this.destinationRegionIds = destinationRegionIds;
        return this;
    }
    public java.util.List<String> getDestinationRegionIds() {
        return this.destinationRegionIds;
    }

    public ModifyCenRouteMapRequest setDestinationRouteTableIds(java.util.List<String> destinationRouteTableIds) {
        this.destinationRouteTableIds = destinationRouteTableIds;
        return this;
    }
    public java.util.List<String> getDestinationRouteTableIds() {
        return this.destinationRouteTableIds;
    }

    public ModifyCenRouteMapRequest setMapResult(String mapResult) {
        this.mapResult = mapResult;
        return this;
    }
    public String getMapResult() {
        return this.mapResult;
    }

    public ModifyCenRouteMapRequest setMatchAddressType(String matchAddressType) {
        this.matchAddressType = matchAddressType;
        return this;
    }
    public String getMatchAddressType() {
        return this.matchAddressType;
    }

    public ModifyCenRouteMapRequest setMatchAsns(java.util.List<Integer> matchAsns) {
        this.matchAsns = matchAsns;
        return this;
    }
    public java.util.List<Integer> getMatchAsns() {
        return this.matchAsns;
    }

    public ModifyCenRouteMapRequest setMatchCommunitySet(java.util.List<String> matchCommunitySet) {
        this.matchCommunitySet = matchCommunitySet;
        return this;
    }
    public java.util.List<String> getMatchCommunitySet() {
        return this.matchCommunitySet;
    }

    public ModifyCenRouteMapRequest setNextPriority(Integer nextPriority) {
        this.nextPriority = nextPriority;
        return this;
    }
    public Integer getNextPriority() {
        return this.nextPriority;
    }

    public ModifyCenRouteMapRequest setOperateCommunitySet(java.util.List<String> operateCommunitySet) {
        this.operateCommunitySet = operateCommunitySet;
        return this;
    }
    public java.util.List<String> getOperateCommunitySet() {
        return this.operateCommunitySet;
    }

    public ModifyCenRouteMapRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public ModifyCenRouteMapRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifyCenRouteMapRequest setPreference(Integer preference) {
        this.preference = preference;
        return this;
    }
    public Integer getPreference() {
        return this.preference;
    }

    public ModifyCenRouteMapRequest setPrependAsPath(java.util.List<Long> prependAsPath) {
        this.prependAsPath = prependAsPath;
        return this;
    }
    public java.util.List<Long> getPrependAsPath() {
        return this.prependAsPath;
    }

    public ModifyCenRouteMapRequest setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }
    public Integer getPriority() {
        return this.priority;
    }

    public ModifyCenRouteMapRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ModifyCenRouteMapRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ModifyCenRouteMapRequest setRouteMapId(String routeMapId) {
        this.routeMapId = routeMapId;
        return this;
    }
    public String getRouteMapId() {
        return this.routeMapId;
    }

    public ModifyCenRouteMapRequest setRouteTypes(java.util.List<String> routeTypes) {
        this.routeTypes = routeTypes;
        return this;
    }
    public java.util.List<String> getRouteTypes() {
        return this.routeTypes;
    }

    public ModifyCenRouteMapRequest setSourceChildInstanceTypes(java.util.List<String> sourceChildInstanceTypes) {
        this.sourceChildInstanceTypes = sourceChildInstanceTypes;
        return this;
    }
    public java.util.List<String> getSourceChildInstanceTypes() {
        return this.sourceChildInstanceTypes;
    }

    public ModifyCenRouteMapRequest setSourceInstanceIds(java.util.List<String> sourceInstanceIds) {
        this.sourceInstanceIds = sourceInstanceIds;
        return this;
    }
    public java.util.List<String> getSourceInstanceIds() {
        return this.sourceInstanceIds;
    }

    public ModifyCenRouteMapRequest setSourceInstanceIdsReverseMatch(Boolean sourceInstanceIdsReverseMatch) {
        this.sourceInstanceIdsReverseMatch = sourceInstanceIdsReverseMatch;
        return this;
    }
    public Boolean getSourceInstanceIdsReverseMatch() {
        return this.sourceInstanceIdsReverseMatch;
    }

    public ModifyCenRouteMapRequest setSourceRegionIds(java.util.List<String> sourceRegionIds) {
        this.sourceRegionIds = sourceRegionIds;
        return this;
    }
    public java.util.List<String> getSourceRegionIds() {
        return this.sourceRegionIds;
    }

    public ModifyCenRouteMapRequest setSourceRouteTableIds(java.util.List<String> sourceRouteTableIds) {
        this.sourceRouteTableIds = sourceRouteTableIds;
        return this;
    }
    public java.util.List<String> getSourceRouteTableIds() {
        return this.sourceRouteTableIds;
    }

}
