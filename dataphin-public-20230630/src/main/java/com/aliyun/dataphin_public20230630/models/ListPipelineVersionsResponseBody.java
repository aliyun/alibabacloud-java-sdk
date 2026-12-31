// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListPipelineVersionsResponseBody extends TeaModel {
    /**
     * <p>The backend response code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The list of submitted versions.</p>
     */
    @NameInMap("Data")
    public ListPipelineVersionsResponseBodyData data;

    /**
     * <p>The HTTP response code.</p>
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

    public static ListPipelineVersionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPipelineVersionsResponseBody self = new ListPipelineVersionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPipelineVersionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListPipelineVersionsResponseBody setData(ListPipelineVersionsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListPipelineVersionsResponseBodyData getData() {
        return this.data;
    }

    public ListPipelineVersionsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListPipelineVersionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListPipelineVersionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListPipelineVersionsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListPipelineVersionsResponseBodyDataVersions extends TeaModel {
        /**
         * <p>The submission comment.</p>
         * 
         * <strong>example:</strong>
         * <p>Adjust the daily scheduling time to 04:00</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>Specifies whether the version is published. Valid values: true: Published. false: Not published.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Published")
        public Boolean published;

        /**
         * <p>The submission time. It is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1767225600000</p>
         */
        @NameInMap("SubmitTime")
        public Long submitTime;

        /**
         * <p>The display name of the submitter. Do not use this field if the user ID is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("Submitter")
        public String submitter;

        /**
         * <p>The submitted version.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("Version")
        public Integer version;

        public static ListPipelineVersionsResponseBodyDataVersions build(java.util.Map<String, ?> map) throws Exception {
            ListPipelineVersionsResponseBodyDataVersions self = new ListPipelineVersionsResponseBodyDataVersions();
            return TeaModel.build(map, self);
        }

        public ListPipelineVersionsResponseBodyDataVersions setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public ListPipelineVersionsResponseBodyDataVersions setPublished(Boolean published) {
            this.published = published;
            return this;
        }
        public Boolean getPublished() {
            return this.published;
        }

        public ListPipelineVersionsResponseBodyDataVersions setSubmitTime(Long submitTime) {
            this.submitTime = submitTime;
            return this;
        }
        public Long getSubmitTime() {
            return this.submitTime;
        }

        public ListPipelineVersionsResponseBodyDataVersions setSubmitter(String submitter) {
            this.submitter = submitter;
            return this;
        }
        public String getSubmitter() {
            return this.submitter;
        }

        public ListPipelineVersionsResponseBodyDataVersions setVersion(Integer version) {
            this.version = version;
            return this;
        }
        public Integer getVersion() {
            return this.version;
        }

    }

    public static class ListPipelineVersionsResponseBodyData extends TeaModel {
        /**
         * <p>Returns up to 100 recent submit records in descending order of Version, excluding unsubmitted drafts. The first record is the latest submission, which may not be published in dual-environment projects.</p>
         */
        @NameInMap("Versions")
        public java.util.List<ListPipelineVersionsResponseBodyDataVersions> versions;

        public static ListPipelineVersionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListPipelineVersionsResponseBodyData self = new ListPipelineVersionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListPipelineVersionsResponseBodyData setVersions(java.util.List<ListPipelineVersionsResponseBodyDataVersions> versions) {
            this.versions = versions;
            return this;
        }
        public java.util.List<ListPipelineVersionsResponseBodyDataVersions> getVersions() {
            return this.versions;
        }

    }

}
