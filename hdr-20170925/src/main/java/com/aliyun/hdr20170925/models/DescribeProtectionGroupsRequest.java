// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeProtectionGroupsRequest extends TeaModel {
    /**
     * <p>Filters by the replication direction of the protection group. Separate multiple values with commas. A JSON array string is also supported. Valid values:</p>
     * <ul>
     * <li>FORWARD: forward replication (from production to disaster recovery)</li>
     * <li>REVERSED: reverse replication (from disaster recovery to production)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FORWARD,REVERSED</p>
     */
    @NameInMap("Directions")
    public String directions;

    /**
     * <p>The ID of the protection group.</p>
     * 
     * <strong>example:</strong>
     * <p>pg-0006k0i2oc2uokiikou2</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The name of the protection group. The name must be 2 to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>PG-hkg-example</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The page number of the current page in a paged query. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries to return on each page in a paged query. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the peer cloud site.</p>
     * 
     * <strong>example:</strong>
     * <p>uniq</p>
     */
    @NameInMap("RemoteCloudId")
    public String remoteCloudId;

    /**
     * <p>Filters by replication technology type. Separate multiple values with commas. A JSON array string is also supported. Valid values:</p>
     * <ul>
     * <li>hdr_ebs: cloud disk asynchronous replication disaster recovery</li>
     * <li>hdr_cdp: continuous replication disaster recovery</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>hdr_ebs,hdr_cdp</p>
     */
    @NameInMap("ReplicationTypes")
    public String replicationTypes;

    /**
     * <p>The site pair ID.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    /**
     * <p>Filters by disaster recovery type. Separate multiple values with commas. A JSON array string is also supported. Valid values:</p>
     * <ul>
     * <li>zone2zone: cross-zone disaster recovery</li>
     * <li>cloud2cloud: cross-region disaster recovery</li>
     * <li>cross2cloud: cross-cloud disaster recovery</li>
     * <li>onpremise2cloud: on-premises to Alibaba Cloud</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zone2zone,cloud2cloud</p>
     */
    @NameInMap("SitePairTypes")
    public String sitePairTypes;

    /**
     * <p>Filters by the status of the protection group. Separate multiple values with commas. A JSON array string is also supported. For more information about valid values, see the description of the Status field for protection groups.</p>
     * 
     * <strong>example:</strong>
     * <p>replicating,failovered</p>
     */
    @NameInMap("Statuses")
    public String statuses;

    public static DescribeProtectionGroupsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionGroupsRequest self = new DescribeProtectionGroupsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionGroupsRequest setDirections(String directions) {
        this.directions = directions;
        return this;
    }
    public String getDirections() {
        return this.directions;
    }

    public DescribeProtectionGroupsRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public DescribeProtectionGroupsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeProtectionGroupsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeProtectionGroupsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeProtectionGroupsRequest setRemoteCloudId(String remoteCloudId) {
        this.remoteCloudId = remoteCloudId;
        return this;
    }
    public String getRemoteCloudId() {
        return this.remoteCloudId;
    }

    public DescribeProtectionGroupsRequest setReplicationTypes(String replicationTypes) {
        this.replicationTypes = replicationTypes;
        return this;
    }
    public String getReplicationTypes() {
        return this.replicationTypes;
    }

    public DescribeProtectionGroupsRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public DescribeProtectionGroupsRequest setSitePairTypes(String sitePairTypes) {
        this.sitePairTypes = sitePairTypes;
        return this;
    }
    public String getSitePairTypes() {
        return this.sitePairTypes;
    }

    public DescribeProtectionGroupsRequest setStatuses(String statuses) {
        this.statuses = statuses;
        return this;
    }
    public String getStatuses() {
        return this.statuses;
    }

}
