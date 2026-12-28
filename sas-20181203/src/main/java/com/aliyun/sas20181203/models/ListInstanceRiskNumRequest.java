// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListInstanceRiskNumRequest extends TeaModel {
    /**
     * <p>The instance list.</p>
     */
    @NameInMap("InstanceList")
    public java.util.List<ListInstanceRiskNumRequestInstanceList> instanceList;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ListInstanceRiskNumRequest build(java.util.Map<String, ?> map) throws Exception {
        ListInstanceRiskNumRequest self = new ListInstanceRiskNumRequest();
        return TeaModel.build(map, self);
    }

    public ListInstanceRiskNumRequest setInstanceList(java.util.List<ListInstanceRiskNumRequestInstanceList> instanceList) {
        this.instanceList = instanceList;
        return this;
    }
    public java.util.List<ListInstanceRiskNumRequestInstanceList> getInstanceList() {
        return this.instanceList;
    }

    public ListInstanceRiskNumRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static class ListInstanceRiskNumRequestInstanceList extends TeaModel {
        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-wz9fdluqx20mp2x7****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The UUID of the instance. You can call the <a href="https://help.aliyun.com/document_detail/141932.html">DescribeCloudCenterInstances</a> operation to obtain the UUID of the server.</p>
         * 
         * <strong>example:</strong>
         * <p>f2d6e901-1004-4ca8-9dae-53ec04a9****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        public static ListInstanceRiskNumRequestInstanceList build(java.util.Map<String, ?> map) throws Exception {
            ListInstanceRiskNumRequestInstanceList self = new ListInstanceRiskNumRequestInstanceList();
            return TeaModel.build(map, self);
        }

        public ListInstanceRiskNumRequestInstanceList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListInstanceRiskNumRequestInstanceList setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

    }

}
