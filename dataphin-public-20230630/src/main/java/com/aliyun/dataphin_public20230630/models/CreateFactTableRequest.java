// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateFactTableRequest extends TeaModel {
    /**
     * <p>Required. Pass this parameter as a JSON object. Example: {&quot;BizProcessId&quot;:202,&quot;Name&quot;:&quot;fct_payment&quot;,&quot;DisplayName&quot;:&quot;Payment fact table&quot;,&quot;PeriodType&quot;:&quot;DAY&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public CreateFactTableRequestCommand command;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The operator user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. In Basic mode, operations are performed in the production environment. In Standard mode, operations are performed in the development environment. You do not need to specify the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static CreateFactTableRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateFactTableRequest self = new CreateFactTableRequest();
        return TeaModel.build(map, self);
    }

    public CreateFactTableRequest setCommand(CreateFactTableRequestCommand command) {
        this.command = command;
        return this;
    }
    public CreateFactTableRequestCommand getCommand() {
        return this.command;
    }

    public CreateFactTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public CreateFactTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public CreateFactTableRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class CreateFactTableRequestCommand extends TeaModel {
        /**
         * <p>Required. The ID of a single online event, snapshot, or process business activity in the current business unit. Combining multiple business activities to create a multi-transaction fact table is not supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizProcessId")
        public Long bizProcessId;

        /**
         * <p>Optional. The business meaning of the fact table.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0af</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Required. The non-empty Chinese name. This name is displayed in the product console and used for name-based searches.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>联调c21c3ac0af</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Required. The full English name. Follow the table naming conventions of the target project and include the required prefixes to avoid name conflicts with existing tables.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Required. The time granularity. For event and snapshot tables, valid values are DAY, HOUR, and MINUTE. For process tables, only DAY is supported. AnalyticDB for PostgreSQL, OushuDB, and GaussDB support only DAY. SelectDB and Doris do not support MINUTE.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        @NameInMap("PeriodType")
        public String periodType;

        public static CreateFactTableRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            CreateFactTableRequestCommand self = new CreateFactTableRequestCommand();
            return TeaModel.build(map, self);
        }

        public CreateFactTableRequestCommand setBizProcessId(Long bizProcessId) {
            this.bizProcessId = bizProcessId;
            return this;
        }
        public Long getBizProcessId() {
            return this.bizProcessId;
        }

        public CreateFactTableRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateFactTableRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public CreateFactTableRequestCommand setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateFactTableRequestCommand setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

    }

}
