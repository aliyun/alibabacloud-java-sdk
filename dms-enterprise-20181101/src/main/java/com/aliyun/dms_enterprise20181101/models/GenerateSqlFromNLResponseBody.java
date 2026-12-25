// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GenerateSqlFromNLResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public GenerateSqlFromNLResponseBodyData data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The request ID. You can use this ID to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful.</p>
     * <ul>
     * <li><p><strong>true</strong>: The request was successful.</p>
     * </li>
     * <li><p><strong>false</strong>: The request failed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GenerateSqlFromNLResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GenerateSqlFromNLResponseBody self = new GenerateSqlFromNLResponseBody();
        return TeaModel.build(map, self);
    }

    public GenerateSqlFromNLResponseBody setData(GenerateSqlFromNLResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GenerateSqlFromNLResponseBodyData getData() {
        return this.data;
    }

    public GenerateSqlFromNLResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GenerateSqlFromNLResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GenerateSqlFromNLResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GenerateSqlFromNLResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GenerateSqlFromNLResponseBodyDataKnowledgeReferences extends TeaModel {
        /**
         * <p>The content of the knowledge item.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Status&quot;: &quot;OK&quot;}</p>
         */
        @NameInMap("Content")
        public String content;

        /**
         * <p>The status of the knowledge item. Valid values include <code>to_complete</code>, <code>to_review</code>, <code>to_verify</code>, and <code>verified</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>verified</p>
         */
        @NameInMap("Level")
        public String level;

        /**
         * <p>The name of the knowledge item.</p>
         * 
         * <strong>example:</strong>
         * <p>sample_tbl</p>
         */
        @NameInMap("Name")
        public String name;

        public static GenerateSqlFromNLResponseBodyDataKnowledgeReferences build(java.util.Map<String, ?> map) throws Exception {
            GenerateSqlFromNLResponseBodyDataKnowledgeReferences self = new GenerateSqlFromNLResponseBodyDataKnowledgeReferences();
            return TeaModel.build(map, self);
        }

        public GenerateSqlFromNLResponseBodyDataKnowledgeReferences setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public GenerateSqlFromNLResponseBodyDataKnowledgeReferences setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public GenerateSqlFromNLResponseBodyDataKnowledgeReferences setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GenerateSqlFromNLResponseBodyDataSimilarSql extends TeaModel {
        /**
         * <p>The natural language question.</p>
         * 
         * <strong>example:</strong>
         * <p>How many visits does instance xxx have?</p>
         */
        @NameInMap("Question")
        public String question;

        /**
         * <p>The confidence score for the generated SQL statement, ranging from 0 to 1. A higher score indicates greater confidence.</p>
         * 
         * <strong>example:</strong>
         * <p>0.52</p>
         */
        @NameInMap("Score")
        public String score;

        /**
         * <p>A similar SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT * WHERE ResourceType = &quot;ACS::ECS::Instance&quot; AND ResourceGroupId != &quot;rg-xxx&quot;</p>
         */
        @NameInMap("Sql")
        public String sql;

        /**
         * <p>The thought process used to generate the SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>Metric: The user asked about the xx metric. Based on the context, xxx needs to be calculated. Dimension (filter condition): The user&quot;s question mentions the xx condition. Based on the context, the core dimension is xxx. In conclusion, the xxx table and the xxx columns are required. Among the columns, xxx is selected as the projection, xxx is used as the filter condition, and xxx is used as the grouping condition.</p>
         */
        @NameInMap("Thought")
        public String thought;

        public static GenerateSqlFromNLResponseBodyDataSimilarSql build(java.util.Map<String, ?> map) throws Exception {
            GenerateSqlFromNLResponseBodyDataSimilarSql self = new GenerateSqlFromNLResponseBodyDataSimilarSql();
            return TeaModel.build(map, self);
        }

        public GenerateSqlFromNLResponseBodyDataSimilarSql setQuestion(String question) {
            this.question = question;
            return this;
        }
        public String getQuestion() {
            return this.question;
        }

        public GenerateSqlFromNLResponseBodyDataSimilarSql setScore(String score) {
            this.score = score;
            return this;
        }
        public String getScore() {
            return this.score;
        }

        public GenerateSqlFromNLResponseBodyDataSimilarSql setSql(String sql) {
            this.sql = sql;
            return this;
        }
        public String getSql() {
            return this.sql;
        }

        public GenerateSqlFromNLResponseBodyDataSimilarSql setThought(String thought) {
            this.thought = thought;
            return this;
        }
        public String getThought() {
            return this.thought;
        }

    }

    public static class GenerateSqlFromNLResponseBodyDataTables extends TeaModel {
        /**
         * <p>The name of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>ins_1.db1.table1</p>
         */
        @NameInMap("TableName")
        public String tableName;

        public static GenerateSqlFromNLResponseBodyDataTables build(java.util.Map<String, ?> map) throws Exception {
            GenerateSqlFromNLResponseBodyDataTables self = new GenerateSqlFromNLResponseBodyDataTables();
            return TeaModel.build(map, self);
        }

        public GenerateSqlFromNLResponseBodyDataTables setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

    }

    public static class GenerateSqlFromNLResponseBodyData extends TeaModel {
        /**
         * <p>A list of knowledge items referenced during SQL generation.</p>
         */
        @NameInMap("KnowledgeReferences")
        public java.util.List<GenerateSqlFromNLResponseBodyDataKnowledgeReferences> knowledgeReferences;

        /**
         * <p>The natural language question provided as input.</p>
         * 
         * <strong>example:</strong>
         * <p>Query the number of user visits today</p>
         */
        @NameInMap("Question")
        public String question;

        /**
         * <p>A list of similar SQL statements.</p>
         */
        @NameInMap("SimilarSql")
        public java.util.List<GenerateSqlFromNLResponseBodyDataSimilarSql> similarSql;

        /**
         * <p>The generated SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT * FROM table WHERE condition;</p>
         */
        @NameInMap("Sql")
        public String sql;

        /**
         * <p>A list of tables used to generate the SQL statement.</p>
         */
        @NameInMap("Tables")
        public java.util.List<GenerateSqlFromNLResponseBodyDataTables> tables;

        /**
         * <p>The thought process used to generate the SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>The SQL statement was generated based on the analysis of the user’s question and the provided knowledge.</p>
         */
        @NameInMap("Thought")
        public String thought;

        public static GenerateSqlFromNLResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GenerateSqlFromNLResponseBodyData self = new GenerateSqlFromNLResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GenerateSqlFromNLResponseBodyData setKnowledgeReferences(java.util.List<GenerateSqlFromNLResponseBodyDataKnowledgeReferences> knowledgeReferences) {
            this.knowledgeReferences = knowledgeReferences;
            return this;
        }
        public java.util.List<GenerateSqlFromNLResponseBodyDataKnowledgeReferences> getKnowledgeReferences() {
            return this.knowledgeReferences;
        }

        public GenerateSqlFromNLResponseBodyData setQuestion(String question) {
            this.question = question;
            return this;
        }
        public String getQuestion() {
            return this.question;
        }

        public GenerateSqlFromNLResponseBodyData setSimilarSql(java.util.List<GenerateSqlFromNLResponseBodyDataSimilarSql> similarSql) {
            this.similarSql = similarSql;
            return this;
        }
        public java.util.List<GenerateSqlFromNLResponseBodyDataSimilarSql> getSimilarSql() {
            return this.similarSql;
        }

        public GenerateSqlFromNLResponseBodyData setSql(String sql) {
            this.sql = sql;
            return this;
        }
        public String getSql() {
            return this.sql;
        }

        public GenerateSqlFromNLResponseBodyData setTables(java.util.List<GenerateSqlFromNLResponseBodyDataTables> tables) {
            this.tables = tables;
            return this;
        }
        public java.util.List<GenerateSqlFromNLResponseBodyDataTables> getTables() {
            return this.tables;
        }

        public GenerateSqlFromNLResponseBodyData setThought(String thought) {
            this.thought = thought;
            return this;
        }
        public String getThought() {
            return this.thought;
        }

    }

}
