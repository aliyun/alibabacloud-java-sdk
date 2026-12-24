// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class VerifyCheckCustomConfigShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the check item.</p>
     * 
     * <strong>example:</strong>
     * <p>76</p>
     */
    @NameInMap("CheckId")
    public Long checkId;

    /**
     * <p>The input parameters for custom check item validation.</p>
     */
    @NameInMap("CustomCheckConfig")
    public String customCheckConfigShrink;

    /**
     * <p>The list of custom parameter configuration items for the check item.</p>
     */
    @NameInMap("CustomConfigs")
    public java.util.List<VerifyCheckCustomConfigShrinkRequestCustomConfigs> customConfigs;

    /**
     * <p>The repair parameters supported by the repair feature of the check item.</p>
     */
    @NameInMap("RepairConfigs")
    public java.util.List<VerifyCheckCustomConfigShrinkRequestRepairConfigs> repairConfigs;

    /**
     * <p>The ID of the member account in the resource directory. The member account is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The parameter validation type for Threat Detection Service. Valid values:</p>
     * <ul>
     * <li><strong>REPAIR_CONFIG</strong>: repair and custom parameter validation (default)</li>
     * <li><strong>CHECK_ITEM_CONFIG</strong>: custom check item validation</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>REPAIR_CONFIG</p>
     */
    @NameInMap("Type")
    public String type;

    public static VerifyCheckCustomConfigShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        VerifyCheckCustomConfigShrinkRequest self = new VerifyCheckCustomConfigShrinkRequest();
        return TeaModel.build(map, self);
    }

    public VerifyCheckCustomConfigShrinkRequest setCheckId(Long checkId) {
        this.checkId = checkId;
        return this;
    }
    public Long getCheckId() {
        return this.checkId;
    }

    public VerifyCheckCustomConfigShrinkRequest setCustomCheckConfigShrink(String customCheckConfigShrink) {
        this.customCheckConfigShrink = customCheckConfigShrink;
        return this;
    }
    public String getCustomCheckConfigShrink() {
        return this.customCheckConfigShrink;
    }

    public VerifyCheckCustomConfigShrinkRequest setCustomConfigs(java.util.List<VerifyCheckCustomConfigShrinkRequestCustomConfigs> customConfigs) {
        this.customConfigs = customConfigs;
        return this;
    }
    public java.util.List<VerifyCheckCustomConfigShrinkRequestCustomConfigs> getCustomConfigs() {
        return this.customConfigs;
    }

    public VerifyCheckCustomConfigShrinkRequest setRepairConfigs(java.util.List<VerifyCheckCustomConfigShrinkRequestRepairConfigs> repairConfigs) {
        this.repairConfigs = repairConfigs;
        return this;
    }
    public java.util.List<VerifyCheckCustomConfigShrinkRequestRepairConfigs> getRepairConfigs() {
        return this.repairConfigs;
    }

    public VerifyCheckCustomConfigShrinkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public VerifyCheckCustomConfigShrinkRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public static class VerifyCheckCustomConfigShrinkRequestCustomConfigs extends TeaModel {
        /**
         * <p>The name of the custom configuration item for the check item. The name must be unique within the same check item.</p>
         * 
         * <strong>example:</strong>
         * <p>IPList</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The operation type for the custom configuration item of the check item. Set this parameter to DELETE only when deleting the item. Do not set this parameter for create or update operations.</p>
         * 
         * <strong>example:</strong>
         * <p>DELETE</p>
         */
        @NameInMap("Operation")
        public String operation;

        /**
         * <p>The user-configured value string of the custom configuration item for the check item.</p>
         * 
         * <strong>example:</strong>
         * <p>10.12.4.XX</p>
         */
        @NameInMap("Value")
        public String value;

        public static VerifyCheckCustomConfigShrinkRequestCustomConfigs build(java.util.Map<String, ?> map) throws Exception {
            VerifyCheckCustomConfigShrinkRequestCustomConfigs self = new VerifyCheckCustomConfigShrinkRequestCustomConfigs();
            return TeaModel.build(map, self);
        }

        public VerifyCheckCustomConfigShrinkRequestCustomConfigs setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public VerifyCheckCustomConfigShrinkRequestCustomConfigs setOperation(String operation) {
            this.operation = operation;
            return this;
        }
        public String getOperation() {
            return this.operation;
        }

        public VerifyCheckCustomConfigShrinkRequestCustomConfigs setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class VerifyCheckCustomConfigShrinkRequestRepairConfigs extends TeaModel {
        /**
         * <p>The ID of the repair flow corresponding to the repair operation.</p>
         * 
         * <strong>example:</strong>
         * <p>7fec0a3395b345c18f108ffc9fc0****</p>
         */
        @NameInMap("FlowId")
        public String flowId;

        /**
         * <p>The name of the repair parameter for the check item. The name must be unique within the same check item.</p>
         * 
         * <strong>example:</strong>
         * <p>IPLists</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The operation type for the custom configuration item of the check item. Set this parameter to DELETE only when deleting the item. Do not set this parameter for create or update operations.</p>
         * 
         * <strong>example:</strong>
         * <p>DELETE</p>
         */
        @NameInMap("Operation")
        public String operation;

        /**
         * <p>The user-configured value string of the repair configuration item for the check item.</p>
         * 
         * <strong>example:</strong>
         * <p>172.26.49.XX</p>
         */
        @NameInMap("Value")
        public String value;

        public static VerifyCheckCustomConfigShrinkRequestRepairConfigs build(java.util.Map<String, ?> map) throws Exception {
            VerifyCheckCustomConfigShrinkRequestRepairConfigs self = new VerifyCheckCustomConfigShrinkRequestRepairConfigs();
            return TeaModel.build(map, self);
        }

        public VerifyCheckCustomConfigShrinkRequestRepairConfigs setFlowId(String flowId) {
            this.flowId = flowId;
            return this;
        }
        public String getFlowId() {
            return this.flowId;
        }

        public VerifyCheckCustomConfigShrinkRequestRepairConfigs setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public VerifyCheckCustomConfigShrinkRequestRepairConfigs setOperation(String operation) {
            this.operation = operation;
            return this;
        }
        public String getOperation() {
            return this.operation;
        }

        public VerifyCheckCustomConfigShrinkRequestRepairConfigs setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
