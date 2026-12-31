// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ComparePipelineVersionsResponseBody extends TeaModel {
    /**
     * <p>The backend response code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The version snapshots and comparison results.</p>
     */
    @NameInMap("Data")
    public ComparePipelineVersionsResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid parameter</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>82E78D6B-AA8F-1FEF-8AA3-5C9DA2A79140</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ComparePipelineVersionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ComparePipelineVersionsResponseBody self = new ComparePipelineVersionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ComparePipelineVersionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ComparePipelineVersionsResponseBody setData(ComparePipelineVersionsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ComparePipelineVersionsResponseBodyData getData() {
        return this.data;
    }

    public ComparePipelineVersionsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ComparePipelineVersionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ComparePipelineVersionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ComparePipelineVersionsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ComparePipelineVersionsResponseBodyDataLeft extends TeaModel {
        /**
         * <p>The normalized JSON object string of the basic information. pipelineName indicates the task name, directory indicates the folder, owner indicates the owner ID, mode indicates the configuration mode, settings indicates the runtime settings object, and enableArrow indicates whether Arrow is enabled. Unset keys may be omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;directory&quot;:&quot;/orders&quot;,&quot;enableArrow&quot;:false,&quot;mode&quot;:&quot;PIPELINE&quot;,&quot;owner&quot;:&quot;12345&quot;,&quot;pipelineName&quot;:&quot;orders_daily&quot;,&quot;settings&quot;:{&quot;speed&quot;:{&quot;concurrent&quot;:5}}}</p>
         */
        @NameInMap("BasicInfo")
        public String basicInfo;

        /**
         * <p>The normalized JSON string of the execution configuration or script. steps indicates the execution steps, and order.hops indicates the connections. Steps, connections, and exception handling relationships are sorted, while column mappings retain their original order. You can directly compare the left and right strings. Incremental updates in graph mode require reassembly according to the Steps and Hops of OAPipelineConfig.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;steps&quot;:[{&quot;name&quot;:&quot;read_orders&quot;,&quot;category&quot;:&quot;reader&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders&quot;,&quot;column&quot;:[&quot;id&quot;]}},{&quot;name&quot;:&quot;write_orders&quot;,&quot;category&quot;:&quot;writer&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders_copy&quot;,&quot;column&quot;:[&quot;id&quot;]}}],&quot;order&quot;:{&quot;hops&quot;:[{&quot;from&quot;:&quot;read_orders&quot;,&quot;to&quot;:&quot;write_orders&quot;}]}}</p>
         */
        @NameInMap("PipelineConfig")
        public String pipelineConfig;

        /**
         * <p>The normalized JSON object string of the scheduling snapshot. Internal keys include scheduleIntervalType (cycle), cronExpression (scheduling time), and owner (owner ID). The value is {} when no scheduling configuration exists. You can directly compare the left and right strings. The snapshot may contain read-only fields. When updating, select only the keys to be modified that are supported by OAScheduleConfig.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cronExpression&quot;:&quot;0 0 1 * * ?&quot;}</p>
         */
        @NameInMap("ScheduleConfig")
        public String scheduleConfig;

        /**
         * <p>The commit version number of this side. The current draft does not have a commit version number.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("Version")
        public Integer version;

        public static ComparePipelineVersionsResponseBodyDataLeft build(java.util.Map<String, ?> map) throws Exception {
            ComparePipelineVersionsResponseBodyDataLeft self = new ComparePipelineVersionsResponseBodyDataLeft();
            return TeaModel.build(map, self);
        }

        public ComparePipelineVersionsResponseBodyDataLeft setBasicInfo(String basicInfo) {
            this.basicInfo = basicInfo;
            return this;
        }
        public String getBasicInfo() {
            return this.basicInfo;
        }

        public ComparePipelineVersionsResponseBodyDataLeft setPipelineConfig(String pipelineConfig) {
            this.pipelineConfig = pipelineConfig;
            return this;
        }
        public String getPipelineConfig() {
            return this.pipelineConfig;
        }

        public ComparePipelineVersionsResponseBodyDataLeft setScheduleConfig(String scheduleConfig) {
            this.scheduleConfig = scheduleConfig;
            return this;
        }
        public String getScheduleConfig() {
            return this.scheduleConfig;
        }

        public ComparePipelineVersionsResponseBodyDataLeft setVersion(Integer version) {
            this.version = version;
            return this;
        }
        public Integer getVersion() {
            return this.version;
        }

    }

    public static class ComparePipelineVersionsResponseBodyDataRight extends TeaModel {
        /**
         * <p>The normalized JSON object string of the basic information. pipelineName indicates the task name, directory indicates the folder, owner indicates the owner ID, mode indicates the configuration mode, settings indicates the runtime settings object, and enableArrow indicates whether Arrow is enabled. Unset keys may be omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;directory&quot;:&quot;/orders&quot;,&quot;enableArrow&quot;:false,&quot;mode&quot;:&quot;PIPELINE&quot;,&quot;owner&quot;:&quot;12345&quot;,&quot;pipelineName&quot;:&quot;orders_daily&quot;,&quot;settings&quot;:{&quot;speed&quot;:{&quot;concurrent&quot;:5}}}</p>
         */
        @NameInMap("BasicInfo")
        public String basicInfo;

        /**
         * <p>The normalized JSON string of the execution configuration or script. steps indicates the execution steps, and order.hops indicates the connections. Steps, connections, and exception handling relationships are sorted, while column mappings retain their original order. You can directly compare the left and right strings. Incremental updates in graph mode require reassembly according to the Steps and Hops of OAPipelineConfig.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;steps&quot;:[{&quot;name&quot;:&quot;read_orders&quot;,&quot;category&quot;:&quot;reader&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders&quot;,&quot;column&quot;:[&quot;id&quot;]}},{&quot;name&quot;:&quot;write_orders&quot;,&quot;category&quot;:&quot;writer&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders_copy&quot;,&quot;column&quot;:[&quot;id&quot;]}}],&quot;order&quot;:{&quot;hops&quot;:[{&quot;from&quot;:&quot;read_orders&quot;,&quot;to&quot;:&quot;write_orders&quot;}]}}</p>
         */
        @NameInMap("PipelineConfig")
        public String pipelineConfig;

        /**
         * <p>The normalized JSON object string of the scheduling snapshot. Internal keys include scheduleIntervalType (cycle), cronExpression (scheduling time), and owner (owner ID). The value is {} when no scheduling configuration exists. You can directly compare the left and right strings. The snapshot may contain read-only fields. When updating, select only the keys to be modified that are supported by OAScheduleConfig.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cronExpression&quot;:&quot;0 0 4 * * ?&quot;}</p>
         */
        @NameInMap("ScheduleConfig")
        public String scheduleConfig;

        /**
         * <p>The right commit version number. If RightVersion is not specified, the latest submitted version is used for BASIC projects, and the latest published version is used for dual-environment projects.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("Version")
        public Integer version;

        public static ComparePipelineVersionsResponseBodyDataRight build(java.util.Map<String, ?> map) throws Exception {
            ComparePipelineVersionsResponseBodyDataRight self = new ComparePipelineVersionsResponseBodyDataRight();
            return TeaModel.build(map, self);
        }

        public ComparePipelineVersionsResponseBodyDataRight setBasicInfo(String basicInfo) {
            this.basicInfo = basicInfo;
            return this;
        }
        public String getBasicInfo() {
            return this.basicInfo;
        }

        public ComparePipelineVersionsResponseBodyDataRight setPipelineConfig(String pipelineConfig) {
            this.pipelineConfig = pipelineConfig;
            return this;
        }
        public String getPipelineConfig() {
            return this.pipelineConfig;
        }

        public ComparePipelineVersionsResponseBodyDataRight setScheduleConfig(String scheduleConfig) {
            this.scheduleConfig = scheduleConfig;
            return this;
        }
        public String getScheduleConfig() {
            return this.scheduleConfig;
        }

        public ComparePipelineVersionsResponseBodyDataRight setVersion(Integer version) {
            this.version = version;
            return this;
        }
        public Integer getVersion() {
            return this.version;
        }

    }

    public static class ComparePipelineVersionsResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether the basic information is consistent. A value of true indicates that the basic information is consistent. A value of false indicates that differences exist.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("BasicInfoEqual")
        public Boolean basicInfoEqual;

        /**
         * <p>The left snapshot.</p>
         */
        @NameInMap("Left")
        public ComparePipelineVersionsResponseBodyDataLeft left;

        /**
         * <p>Indicates whether the pipeline configuration is consistent. A value of true indicates that the pipeline configuration is consistent. A value of false indicates that differences exist.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PipelineConfigEqual")
        public Boolean pipelineConfigEqual;

        /**
         * <p>The right snapshot.</p>
         */
        @NameInMap("Right")
        public ComparePipelineVersionsResponseBodyDataRight right;

        /**
         * <p>Indicates whether the scheduling configuration is consistent. A value of true indicates that the scheduling configuration is consistent. A value of false indicates that differences exist.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("ScheduleConfigEqual")
        public Boolean scheduleConfigEqual;

        public static ComparePipelineVersionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ComparePipelineVersionsResponseBodyData self = new ComparePipelineVersionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ComparePipelineVersionsResponseBodyData setBasicInfoEqual(Boolean basicInfoEqual) {
            this.basicInfoEqual = basicInfoEqual;
            return this;
        }
        public Boolean getBasicInfoEqual() {
            return this.basicInfoEqual;
        }

        public ComparePipelineVersionsResponseBodyData setLeft(ComparePipelineVersionsResponseBodyDataLeft left) {
            this.left = left;
            return this;
        }
        public ComparePipelineVersionsResponseBodyDataLeft getLeft() {
            return this.left;
        }

        public ComparePipelineVersionsResponseBodyData setPipelineConfigEqual(Boolean pipelineConfigEqual) {
            this.pipelineConfigEqual = pipelineConfigEqual;
            return this;
        }
        public Boolean getPipelineConfigEqual() {
            return this.pipelineConfigEqual;
        }

        public ComparePipelineVersionsResponseBodyData setRight(ComparePipelineVersionsResponseBodyDataRight right) {
            this.right = right;
            return this;
        }
        public ComparePipelineVersionsResponseBodyDataRight getRight() {
            return this.right;
        }

        public ComparePipelineVersionsResponseBodyData setScheduleConfigEqual(Boolean scheduleConfigEqual) {
            this.scheduleConfigEqual = scheduleConfigEqual;
            return this;
        }
        public Boolean getScheduleConfigEqual() {
            return this.scheduleConfigEqual;
        }

    }

}
