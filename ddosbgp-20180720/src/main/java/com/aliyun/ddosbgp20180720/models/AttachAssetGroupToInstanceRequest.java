// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddosbgp20180720.models;

import com.aliyun.tea.*;

public class AttachAssetGroupToInstanceRequest extends TeaModel {
    /**
     * <p>The information about the asset groups to associate.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("AssetGroupList")
    public java.util.List<AttachAssetGroupToInstanceRequestAssetGroupList> assetGroupList;

    /**
     * <p>The ID of the purchased Anti-DDoS Origin instance with which you want to associate the asset group. The ID is prefixed with ddosbgp-cn-.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/118698.html">DescribeInstanceList</a> operation to query the IDs of existing instances. If no available instance is found, purchase an instance on the Anti-DDoS Origin 2.0 buy page first.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ddosbgp-cn-n6w1r7nz****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The region ID of the Anti-DDoS Origin instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/118703.html">DescribeRegions</a> operation to query all region IDs supported by Anti-DDoS Origin.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static AttachAssetGroupToInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        AttachAssetGroupToInstanceRequest self = new AttachAssetGroupToInstanceRequest();
        return TeaModel.build(map, self);
    }

    public AttachAssetGroupToInstanceRequest setAssetGroupList(java.util.List<AttachAssetGroupToInstanceRequestAssetGroupList> assetGroupList) {
        this.assetGroupList = assetGroupList;
        return this;
    }
    public java.util.List<AttachAssetGroupToInstanceRequestAssetGroupList> getAssetGroupList() {
        return this.assetGroupList;
    }

    public AttachAssetGroupToInstanceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public AttachAssetGroupToInstanceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public static class AttachAssetGroupToInstanceRequestAssetGroupList extends TeaModel {
        /**
         * <p>The UID of the member accounts to which the asset group belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1743970208320***</p>
         */
        @NameInMap("MemberUid")
        public String memberUid;

        /**
         * <p>The ID of the asset instance to add. For WAF, this parameter specifies the WAF instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf-test-001</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The region ID of the asset instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The type of the asset group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf</p>
         */
        @NameInMap("Type")
        public String type;

        public static AttachAssetGroupToInstanceRequestAssetGroupList build(java.util.Map<String, ?> map) throws Exception {
            AttachAssetGroupToInstanceRequestAssetGroupList self = new AttachAssetGroupToInstanceRequestAssetGroupList();
            return TeaModel.build(map, self);
        }

        public AttachAssetGroupToInstanceRequestAssetGroupList setMemberUid(String memberUid) {
            this.memberUid = memberUid;
            return this;
        }
        public String getMemberUid() {
            return this.memberUid;
        }

        public AttachAssetGroupToInstanceRequestAssetGroupList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public AttachAssetGroupToInstanceRequestAssetGroupList setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public AttachAssetGroupToInstanceRequestAssetGroupList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
