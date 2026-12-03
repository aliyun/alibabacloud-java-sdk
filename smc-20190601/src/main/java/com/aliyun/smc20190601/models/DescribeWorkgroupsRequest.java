// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.smc20190601.models;

import com.aliyun.tea.*;

public class DescribeWorkgroupsRequest extends TeaModel {
    /**
     * <p>The workgroup name.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Name")
    public String name;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The page number of the workgroup list. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page for a paged query. Maximum value: 50. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    /**
     * <p>The status of the workgroup. Valid values:</p>
     * <ul>
     * <li>NotStarted: not started</li>
     * <li>InProgress: in progress</li>
     * <li>Cutover: in cutover</li>
     * <li>Completed: completed</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>InProgress</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The tag array. Array length: 1 to 20. If the array contains multiple tag objects, the tag keys must be unique.</p>
     */
    @NameInMap("Tag")
    public java.util.List<DescribeWorkgroupsRequestTag> tag;

    /**
     * <p>The list of workgroup IDs. You can specify up to 50 workgroup IDs.</p>
     */
    @NameInMap("WorkgroupId")
    public java.util.List<String> workgroupId;

    public static DescribeWorkgroupsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeWorkgroupsRequest self = new DescribeWorkgroupsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeWorkgroupsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeWorkgroupsRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public DescribeWorkgroupsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeWorkgroupsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeWorkgroupsRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public DescribeWorkgroupsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeWorkgroupsRequest setTag(java.util.List<DescribeWorkgroupsRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<DescribeWorkgroupsRequestTag> getTag() {
        return this.tag;
    }

    public DescribeWorkgroupsRequest setWorkgroupId(java.util.List<String> workgroupId) {
        this.workgroupId = workgroupId;
        return this;
    }
    public java.util.List<String> getWorkgroupId() {
        return this.workgroupId;
    }

    public static class DescribeWorkgroupsRequestTag extends TeaModel {
        /**
         * <p>The tag key of the workgroup. The tag key can be up to 128 characters in length. If you specify this parameter, the value cannot be an empty string. The value cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>TestKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value of the workgroup. The tag value can be up to 128 characters in length. If you specify this parameter, the value can be an empty string. The value cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>TestValue</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeWorkgroupsRequestTag build(java.util.Map<String, ?> map) throws Exception {
            DescribeWorkgroupsRequestTag self = new DescribeWorkgroupsRequestTag();
            return TeaModel.build(map, self);
        }

        public DescribeWorkgroupsRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeWorkgroupsRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
