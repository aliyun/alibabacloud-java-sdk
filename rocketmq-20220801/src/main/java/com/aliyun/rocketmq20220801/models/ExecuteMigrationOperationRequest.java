// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rocketmq20220801.models;

import com.aliyun.tea.*;

public class ExecuteMigrationOperationRequest extends TeaModel {
    /**
     * <p>The operation parameters.</p>
     */
    @NameInMap("operationParam")
    public ExecuteMigrationOperationRequestOperationParam operationParam;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rmq-cn-x0r37kel***</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    public static ExecuteMigrationOperationRequest build(java.util.Map<String, ?> map) throws Exception {
        ExecuteMigrationOperationRequest self = new ExecuteMigrationOperationRequest();
        return TeaModel.build(map, self);
    }

    public ExecuteMigrationOperationRequest setOperationParam(ExecuteMigrationOperationRequestOperationParam operationParam) {
        this.operationParam = operationParam;
        return this;
    }
    public ExecuteMigrationOperationRequestOperationParam getOperationParam() {
        return this.operationParam;
    }

    public ExecuteMigrationOperationRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public static class ExecuteMigrationOperationRequestOperationParam extends TeaModel {
        /**
         * <p>The parameter information. The parameter type is a JSON string. Refer to the examples.</p>
         * <p>Valid values for the action field:</p>
         * <ul>
         * <li>MIGRATE_FORWARD: Migrate forward.</li>
         * <li>MIGRATE_BACKWARD: Migrate backward.</li>
         * </ul>
         * <p>Valid values for the targetStage field:</p>
         * <ul>
         * <li>MIGRATE_WAIT: Read and write the source cluster.</li>
         * <li>DOUBLE_READ: Write to the source cluster with redundant reads.</li>
         * <li>SWITCH_WRITE: Write to the destination cluster with redundant reads.</li>
         * <li>MIGRATE_FINISH: Read and write the destination cluster.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>For forward migration, you can only advance to the next stage sequentially.</li>
         * <li>For rollback, you can roll back to any previous stage.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Migrate forward: {&quot;action&quot;:&quot;MIGRATE_FORWARD&quot;,&quot;targetStage&quot;:&quot;MIGRATE_FINISH&quot;}</p>
         * <p>Migrate backward: {&quot;action&quot;:&quot;MIGRATE_BACKWARD&quot;,&quot;targetStage&quot;:&quot;MIGRATE_WAIT&quot;}</p>
         */
        @NameInMap("paramData")
        public Object paramData;

        public static ExecuteMigrationOperationRequestOperationParam build(java.util.Map<String, ?> map) throws Exception {
            ExecuteMigrationOperationRequestOperationParam self = new ExecuteMigrationOperationRequestOperationParam();
            return TeaModel.build(map, self);
        }

        public ExecuteMigrationOperationRequestOperationParam setParamData(Object paramData) {
            this.paramData = paramData;
            return this;
        }
        public Object getParamData() {
            return this.paramData;
        }

    }

}
