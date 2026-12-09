// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeProtectionGroupsRequest extends TeaModel {
    /**
     * <p>Filters protection groups by replication direction. You can specify multiple values separated by commas or use a JSON array string. Valid values:</p>
     * <ul>
     * <li>FORWARD: Forward replication from production to disaster recovery.</li>
     * <li>REVERSED: Reverse replication from disaster recovery to production.</li>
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
     * <p>The page number of the current page in a paging query. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The Settings of the number of entries per page in a paging query. Default value: 10.</p>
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
     * <p>Filters protection groups by replication technology type. You can specify multiple values separated by commas or use a JSON array string. Valid values:</p>
     * <ul>
     * <li>hdr_ebs: Cloud disk asynchronous replication.</li>
     * <li>hdr_cdp: Continuous replication.</li>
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
     * <p>Filters protection groups by disaster recovery type. You can specify multiple values separated by commas or use a JSON array string. Valid values:</p>
     * <ul>
     * <li>zone2zone: Cross-zone disaster recovery.</li>
     * <li>cloud2cloud: Cross-region disaster recovery.</li>
     * <li>cross2cloud: Cross-cloud disaster recovery.</li>
     * <li>onpremise2cloud: On-premises to Alibaba Cloud.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zone2zone,cloud2cloud</p>
     */
    @NameInMap("SitePairTypes")
    public String sitePairTypes;

    /**
     * <p>Filters protection groups by status. You can specify multiple values separated by commas or use a JSON array string. For more information about valid values, see the description of the Status field for protection groups.</p>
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
