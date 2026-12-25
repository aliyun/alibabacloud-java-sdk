// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GenerateSqlFromNLRequest extends TeaModel {
    /**
     * <p>The database ID. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain this ID.</p>
     * <p>The API operation uses the schema from this database to generate the SQL statement.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1***</p>
     */
    @NameInMap("DbId")
    public String dbId;

    /**
     * <p>The SQL dialect. If unspecified, the system defaults to <code>MySQL</code> and generates a standard SQL statement.</p>
     * 
     * <strong>example:</strong>
     * <p>MySQL</p>
     */
    @NameInMap("Dialect")
    public String dialect;

    /**
     * <p>Supplementary business information to help the model better understand the question.</p>
     * 
     * <strong>example:</strong>
     * <p>state&gt;0 indicates success</p>
     */
    @NameInMap("Knowledge")
    public String knowledge;

    /**
     * <p>The processing level. The default value is <code>base</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>base</p>
     */
    @NameInMap("Level")
    public String level;

    /**
     * <p>The Qwen series model to use.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-plus</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The natural language question to convert into an SQL statement.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Query the number of user visits today</p>
     */
    @NameInMap("Question")
    public String question;

    /**
     * <p>The Alibaba Cloud account ID of the user who calls the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>21400447956867****</p>
     */
    @NameInMap("RealLoginUserUid")
    public String realLoginUserUid;

    /**
     * <p>A comma-separated list of table names. If specified, the model uses only these tables to generate the SQL statement.</p>
     * 
     * <strong>example:</strong>
     * <p>users,orders</p>
     */
    @NameInMap("TableNames")
    public String tableNames;

    public static GenerateSqlFromNLRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateSqlFromNLRequest self = new GenerateSqlFromNLRequest();
        return TeaModel.build(map, self);
    }

    public GenerateSqlFromNLRequest setDbId(String dbId) {
        this.dbId = dbId;
        return this;
    }
    public String getDbId() {
        return this.dbId;
    }

    public GenerateSqlFromNLRequest setDialect(String dialect) {
        this.dialect = dialect;
        return this;
    }
    public String getDialect() {
        return this.dialect;
    }

    public GenerateSqlFromNLRequest setKnowledge(String knowledge) {
        this.knowledge = knowledge;
        return this;
    }
    public String getKnowledge() {
        return this.knowledge;
    }

    public GenerateSqlFromNLRequest setLevel(String level) {
        this.level = level;
        return this;
    }
    public String getLevel() {
        return this.level;
    }

    public GenerateSqlFromNLRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public GenerateSqlFromNLRequest setQuestion(String question) {
        this.question = question;
        return this;
    }
    public String getQuestion() {
        return this.question;
    }

    public GenerateSqlFromNLRequest setRealLoginUserUid(String realLoginUserUid) {
        this.realLoginUserUid = realLoginUserUid;
        return this;
    }
    public String getRealLoginUserUid() {
        return this.realLoginUserUid;
    }

    public GenerateSqlFromNLRequest setTableNames(String tableNames) {
        this.tableNames = tableNames;
        return this;
    }
    public String getTableNames() {
        return this.tableNames;
    }

}
