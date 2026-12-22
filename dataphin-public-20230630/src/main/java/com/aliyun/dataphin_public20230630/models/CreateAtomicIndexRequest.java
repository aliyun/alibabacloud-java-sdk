// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateAtomicIndexRequest extends TeaModel {
    /**
     * <p>必填，以 JSON 对象传入。以下示例使用事件事实表。示例 {&quot;Name&quot;:&quot;pay_amount&quot;,&quot;DisplayName&quot;:&quot;支付金额&quot;,&quot;BizEntityId&quot;:202,&quot;DataType&quot;:&quot;DOUBLE&quot;,&quot;Logics&quot;:[{&quot;ModelId&quot;:301,&quot;Expression&quot;:&quot;SUM(amount)&quot;,&quot;IsAccSum&quot;:true}]}。示例中的 ID、名称和表达式请替换为实际值。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public CreateAtomicIndexRequestCommand command;

    /**
     * <p>必填，操作所在的租户 ID。项目、业务板块及引用的模型必须属于该租户。后续查询和提交使用同一租户。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>选填，实际操作用户的 ID 字符串。操作后查询异步结果时，须保持操作用户一致。</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>必填，传目标项目的正整数 ID。基础模式操作生产环境，标准模式操作开发环境，无需另传 Env。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static CreateAtomicIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAtomicIndexRequest self = new CreateAtomicIndexRequest();
        return TeaModel.build(map, self);
    }

    public CreateAtomicIndexRequest setCommand(CreateAtomicIndexRequestCommand command) {
        this.command = command;
        return this;
    }
    public CreateAtomicIndexRequestCommand getCommand() {
        return this.command;
    }

    public CreateAtomicIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public CreateAtomicIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public CreateAtomicIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class CreateAtomicIndexRequestCommandLogics extends TeaModel {
        /**
         * <p>必填，传基于本项来源字段的计算表达式，如 SUM(amount)。不要传完整 SELECT 语句。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SUM(rpc_amount)</p>
         */
        @NameInMap("Expression")
        public String expression;

        /**
         * <p>每条计算逻辑必填，传布尔值 true 或 false，表示结果能否累加。不可用省略代替 false。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsAccSum")
        public Boolean isAccSum;

        /**
         * <p>必填，业务对象选择其已关联的维度表，业务活动选择其已关联的事实表。传有查看权限的已提交逻辑表 ID。每种时效配置一条逻辑，不支持流式表。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223390</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>事件事实表可省略。流程事实表必填，传该表已提交的事件时间字段 ID。维度表和快照事实表必填，传统计周期标识字段 ID，并填写 TimeFormat。</p>
         * 
         * <strong>example:</strong>
         * <p>223393</p>
         */
        @NameInMap("TimeColumnId")
        public Long timeColumnId;

        /**
         * <p>维度表和快照事实表必填，写与 TimeColumnId 中数据一致的时间格式，如 yyyyMMdd。事件、流程事实表可省略。</p>
         * 
         * <strong>example:</strong>
         * <p>yyyy-MM-dd HH:mm:ss</p>
         */
        @NameInMap("TimeFormat")
        public String timeFormat;

        public static CreateAtomicIndexRequestCommandLogics build(java.util.Map<String, ?> map) throws Exception {
            CreateAtomicIndexRequestCommandLogics self = new CreateAtomicIndexRequestCommandLogics();
            return TeaModel.build(map, self);
        }

        public CreateAtomicIndexRequestCommandLogics setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

        public CreateAtomicIndexRequestCommandLogics setIsAccSum(Boolean isAccSum) {
            this.isAccSum = isAccSum;
            return this;
        }
        public Boolean getIsAccSum() {
            return this.isAccSum;
        }

        public CreateAtomicIndexRequestCommandLogics setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public CreateAtomicIndexRequestCommandLogics setTimeColumnId(Long timeColumnId) {
            this.timeColumnId = timeColumnId;
            return this;
        }
        public Long getTimeColumnId() {
            return this.timeColumnId;
        }

        public CreateAtomicIndexRequestCommandLogics setTimeFormat(String timeFormat) {
            this.timeFormat = timeFormat;
            return this;
        }
        public String getTimeFormat() {
            return this.timeFormat;
        }

    }

    public static class CreateAtomicIndexRequestCommand extends TeaModel {
        /**
         * <p>必填，传当前业务板块中已上线的业务对象或业务活动 ID。选择业务对象时使用维度表，选择业务活动时使用事实表。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizEntityId")
        public Long bizEntityId;

        /**
         * <p>必填，指标结果的数据类型，例如 BIGINT 或 DOUBLE。须与计算结果和项目引擎相符。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>选填，填写业务含义。</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>必填，非空中文名，用于在产品界面展示和按名称检索。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>联调c21c3ac0aa</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>必填，传非空数组。每个时效只配置一次。每项都须指定 IsAccSum，包括 false。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Logics")
        public java.util.List<CreateAtomicIndexRequestCommandLogics> logics;

        /**
         * <p>选填，指标的业务口径说明，如“按订单实付金额统计，扣除退款”。不用于执行计算。</p>
         * 
         * <strong>example:</strong>
         * <p>汇总联调金额</p>
         */
        @NameInMap("MetricDefinition")
        public String metricDefinition;

        /**
         * <p>必填，传完整英文名。请使用符合命名规范的唯一英文名，后续表达式引用时使用英文名。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aa</p>
         */
        @NameInMap("Name")
        public String name;

        public static CreateAtomicIndexRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            CreateAtomicIndexRequestCommand self = new CreateAtomicIndexRequestCommand();
            return TeaModel.build(map, self);
        }

        public CreateAtomicIndexRequestCommand setBizEntityId(Long bizEntityId) {
            this.bizEntityId = bizEntityId;
            return this;
        }
        public Long getBizEntityId() {
            return this.bizEntityId;
        }

        public CreateAtomicIndexRequestCommand setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public CreateAtomicIndexRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateAtomicIndexRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public CreateAtomicIndexRequestCommand setLogics(java.util.List<CreateAtomicIndexRequestCommandLogics> logics) {
            this.logics = logics;
            return this;
        }
        public java.util.List<CreateAtomicIndexRequestCommandLogics> getLogics() {
            return this.logics;
        }

        public CreateAtomicIndexRequestCommand setMetricDefinition(String metricDefinition) {
            this.metricDefinition = metricDefinition;
            return this;
        }
        public String getMetricDefinition() {
            return this.metricDefinition;
        }

        public CreateAtomicIndexRequestCommand setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
