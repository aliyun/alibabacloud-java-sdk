// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsGroupListRequest extends TeaModel {
    /**
     * <p>The group ID used for fuzzy match. If you do not specify this parameter, all group IDs are queried.</p>
     * <p>If you enter GID_ABC, a fuzzy match is performed by using prefix and suffix matching. All group IDs that contain *GID_ABC* are returned, such as GID_test_GID_ABC_123 and GID_ABC_356.</p>
     * 
     * <strong>example:</strong>
     * <p>GID_test_group_id</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The protocol applicable to the queried group IDs. Group IDs for the TCP protocol and the HTTP protocol cannot be shared and must be created separately. Valid values:</p>
     * <ul>
     * <li><strong>tcp</strong>: the default value. This value indicates that the group ID is applicable only to message sending and receiving over the TCP protocol.</li>
     * <li><strong>http</strong>: This value indicates that the group ID is applicable only to message sending and receiving over the HTTP protocol.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>tcp</p>
     */
    @NameInMap("GroupType")
    public String groupType;

    /**
     * <p>The instance ID corresponding to the group ID for which you want to retrieve the resources.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_111111111111_DOxxxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The maximum number of entries per page. Valid values: 1 to 1000. If you do not specify this parameter, pagination is not applied and all data is returned for compatibility with earlier API versions. If you specify this parameter, pagination is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The NextToken returned from the previous call. Do not specify this parameter for the first query. You must specify this parameter together with MaxResults. If you specify only this parameter, a parameter error is reported.</p>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I3FmYAXG****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The list of tags bound to the group IDs. The list can contain up to 20 elements.</p>
     */
    @NameInMap("Tag")
    public java.util.List<OnsGroupListRequestTag> tag;

    public static OnsGroupListRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsGroupListRequest self = new OnsGroupListRequest();
        return TeaModel.build(map, self);
    }

    public OnsGroupListRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public OnsGroupListRequest setGroupType(String groupType) {
        this.groupType = groupType;
        return this;
    }
    public String getGroupType() {
        return this.groupType;
    }

    public OnsGroupListRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public OnsGroupListRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public OnsGroupListRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public OnsGroupListRequest setTag(java.util.List<OnsGroupListRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<OnsGroupListRequestTag> getTag() {
        return this.tag;
    }

    public static class OnsGroupListRequestTag extends TeaModel {
        /**
         * <p>The tag key of the group ID. You must specify both <strong>Key</strong> and <strong>Value</strong> or leave both empty. If you specify both, the system filters group IDs based on the tag. If you leave both empty, all group IDs are queried.</p>
         * <ul>
         * <li>If you specify this parameter, the value cannot be an empty string.</li>
         * <li>The value can be up to 128 characters in length. It cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CartService</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value of the group ID. You must specify both <strong>Key</strong> and <strong>Value</strong> or leave both empty. If you specify both, the system filters group IDs based on the tag. If you leave both empty, all group IDs are queried.</p>
         * <ul>
         * <li>If you specify this parameter, the value can be an empty string.</li>
         * <li>The value can be up to 128 characters in length. It cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ServiceA</p>
         */
        @NameInMap("Value")
        public String value;

        public static OnsGroupListRequestTag build(java.util.Map<String, ?> map) throws Exception {
            OnsGroupListRequestTag self = new OnsGroupListRequestTag();
            return TeaModel.build(map, self);
        }

        public OnsGroupListRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public OnsGroupListRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
