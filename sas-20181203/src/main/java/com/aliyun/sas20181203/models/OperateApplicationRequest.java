// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class OperateApplicationRequest extends TeaModel {
    /**
     * <p>The list of applications for container tamper-proofing.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ContainerWebDefenseApplicationDTOS")
    public java.util.List<OperateApplicationRequestContainerWebDefenseApplicationDTOS> containerWebDefenseApplicationDTOS;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud accounts).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The rule ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>300566</p>
     */
    @NameInMap("RuleId")
    public Long ruleId;

    public static OperateApplicationRequest build(java.util.Map<String, ?> map) throws Exception {
        OperateApplicationRequest self = new OperateApplicationRequest();
        return TeaModel.build(map, self);
    }

    public OperateApplicationRequest setContainerWebDefenseApplicationDTOS(java.util.List<OperateApplicationRequestContainerWebDefenseApplicationDTOS> containerWebDefenseApplicationDTOS) {
        this.containerWebDefenseApplicationDTOS = containerWebDefenseApplicationDTOS;
        return this;
    }
    public java.util.List<OperateApplicationRequestContainerWebDefenseApplicationDTOS> getContainerWebDefenseApplicationDTOS() {
        return this.containerWebDefenseApplicationDTOS;
    }

    public OperateApplicationRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public OperateApplicationRequest setRuleId(Long ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public Long getRuleId() {
        return this.ruleId;
    }

    public static class OperateApplicationRequestContainerWebDefenseApplicationDTOS extends TeaModel {
        /**
         * <p>The ID of the container cluster to query.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeGroupedContainerInstances~~">DescribeGroupedContainerInstances</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ceb68cc58234141828677e383bd21ff0c</p>
         */
        @NameInMap("ClusterId")
        public String clusterId;

        /**
         * <p>The configuration identifier of the application. Valid values:</p>
         * <ul>
         * <li><strong>add</strong>: Applies to the asset.</li>
         * <li><strong>del</strong>: Does not apply to the asset.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>add</p>
         */
        @NameInMap("Flag")
        public String flag;

        /**
         * <p>The unique identifier of the application. This parameter is not required when you add an application.</p>
         * 
         * <strong>example:</strong>
         * <p>196</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The tag value of the application.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>app:app-003</p>
         */
        @NameInMap("Tag")
        public String tag;

        public static OperateApplicationRequestContainerWebDefenseApplicationDTOS build(java.util.Map<String, ?> map) throws Exception {
            OperateApplicationRequestContainerWebDefenseApplicationDTOS self = new OperateApplicationRequestContainerWebDefenseApplicationDTOS();
            return TeaModel.build(map, self);
        }

        public OperateApplicationRequestContainerWebDefenseApplicationDTOS setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public OperateApplicationRequestContainerWebDefenseApplicationDTOS setFlag(String flag) {
            this.flag = flag;
            return this;
        }
        public String getFlag() {
            return this.flag;
        }

        public OperateApplicationRequestContainerWebDefenseApplicationDTOS setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public OperateApplicationRequestContainerWebDefenseApplicationDTOS setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

    }

}
