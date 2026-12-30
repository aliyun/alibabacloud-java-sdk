// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListGovernObjectsResponseBody extends TeaModel {
    /**
     * <p>The backend response code.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The HTTP response code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The details of the backend response exception.</p>
     * 
     * <strong>example:</strong>
     * <p>internal error</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The paged query result.</p>
     */
    @NameInMap("PageResult")
    public ListGovernObjectsResponseBodyPageResult pageResult;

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
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListGovernObjectsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGovernObjectsResponseBody self = new ListGovernObjectsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGovernObjectsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListGovernObjectsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListGovernObjectsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListGovernObjectsResponseBody setPageResult(ListGovernObjectsResponseBodyPageResult pageResult) {
        this.pageResult = pageResult;
        return this;
    }
    public ListGovernObjectsResponseBodyPageResult getPageResult() {
        return this.pageResult;
    }

    public ListGovernObjectsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListGovernObjectsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListGovernObjectsResponseBodyPageResultDataOwners extends TeaModel {
        /**
         * <p>The display name of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Yang Jing2088252351182803</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The ID of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("UserId")
        public String userId;

        public static ListGovernObjectsResponseBodyPageResultDataOwners build(java.util.Map<String, ?> map) throws Exception {
            ListGovernObjectsResponseBodyPageResultDataOwners self = new ListGovernObjectsResponseBodyPageResultDataOwners();
            return TeaModel.build(map, self);
        }

        public ListGovernObjectsResponseBodyPageResultDataOwners setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListGovernObjectsResponseBodyPageResultDataOwners setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class ListGovernObjectsResponseBodyPageResultDataProblem extends TeaModel {
        /**
         * <p>The ID of the object.</p>
         * 
         * <strong>example:</strong>
         * <p>9223058119411358258</p>
         */
        @NameInMap("ObjectId")
        public String objectId;

        /**
         * <p>The ID of the parent object.</p>
         * 
         * <strong>example:</strong>
         * <p>913836</p>
         */
        @NameInMap("ParentObjectId")
        public String parentObjectId;

        /**
         * <p>The contact email for the governance issue.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:126983612986391@gamail.com">126983612986391@gamail.com</a></p>
         */
        @NameInMap("ProblemContactMail")
        public String problemContactMail;

        /**
         * <p>The other contact information for the governance issue.</p>
         * 
         * <strong>example:</strong>
         * <p>Li Si</p>
         */
        @NameInMap("ProblemContactOther")
        public String problemContactOther;

        /**
         * <p>The contact phone number for the governance issue.</p>
         * 
         * <strong>example:</strong>
         * <p>16278902467</p>
         */
        @NameInMap("ProblemContactPhone")
        public String problemContactPhone;

        /**
         * <p>The description of the governance issue.</p>
         * 
         * <strong>example:</strong>
         * <p>Governance issue description</p>
         */
        @NameInMap("ProblemDesc")
        public String problemDesc;

        /**
         * <p>The method used to submit the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>SYSTEM</p>
         */
        @NameInMap("ProblemSubmitType")
        public String problemSubmitType;

        /**
         * <p>The user who submitted the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("ProblemSubmitter")
        public String problemSubmitter;

        /**
         * <p>The username of the user who submitted the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("ProblemSubmitterUserName")
        public String problemSubmitterUserName;

        /**
         * <p>The type of the governance issue.</p>
         */
        @NameInMap("ProblemTypes")
        public java.util.List<String> problemTypes;

        public static ListGovernObjectsResponseBodyPageResultDataProblem build(java.util.Map<String, ?> map) throws Exception {
            ListGovernObjectsResponseBodyPageResultDataProblem self = new ListGovernObjectsResponseBodyPageResultDataProblem();
            return TeaModel.build(map, self);
        }

        public ListGovernObjectsResponseBodyPageResultDataProblem setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public ListGovernObjectsResponseBodyPageResultDataProblem setParentObjectId(String parentObjectId) {
            this.parentObjectId = parentObjectId;
            return this;
        }
        public String getParentObjectId() {
            return this.parentObjectId;
        }

        public ListGovernObjectsResponseBodyPageResultDataProblem setProblemContactMail(String problemContactMail) {
            this.problemContactMail = problemContactMail;
            return this;
        }
        public String getProblemContactMail() {
            return this.problemContactMail;
        }

        public ListGovernObjectsResponseBodyPageResultDataProblem setProblemContactOther(String problemContactOther) {
            this.problemContactOther = problemContactOther;
            return this;
        }
        public String getProblemContactOther() {
            return this.problemContactOther;
        }

        public ListGovernObjectsResponseBodyPageResultDataProblem setProblemContactPhone(String problemContactPhone) {
            this.problemContactPhone = problemContactPhone;
            return this;
        }
        public String getProblemContactPhone() {
            return this.problemContactPhone;
        }

        public ListGovernObjectsResponseBodyPageResultDataProblem setProblemDesc(String problemDesc) {
            this.problemDesc = problemDesc;
            return this;
        }
        public String getProblemDesc() {
            return this.problemDesc;
        }

        public ListGovernObjectsResponseBodyPageResultDataProblem setProblemSubmitType(String problemSubmitType) {
            this.problemSubmitType = problemSubmitType;
            return this;
        }
        public String getProblemSubmitType() {
            return this.problemSubmitType;
        }

        public ListGovernObjectsResponseBodyPageResultDataProblem setProblemSubmitter(String problemSubmitter) {
            this.problemSubmitter = problemSubmitter;
            return this;
        }
        public String getProblemSubmitter() {
            return this.problemSubmitter;
        }

        public ListGovernObjectsResponseBodyPageResultDataProblem setProblemSubmitterUserName(String problemSubmitterUserName) {
            this.problemSubmitterUserName = problemSubmitterUserName;
            return this;
        }
        public String getProblemSubmitterUserName() {
            return this.problemSubmitterUserName;
        }

        public ListGovernObjectsResponseBodyPageResultDataProblem setProblemTypes(java.util.List<String> problemTypes) {
            this.problemTypes = problemTypes;
            return this;
        }
        public java.util.List<String> getProblemTypes() {
            return this.problemTypes;
        }

    }

    public static class ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge extends TeaModel {
        /**
         * <p>The cause of the issue.</p>
         * 
         * <strong>example:</strong>
         * <p>Host exception, instance migrated with data loss</p>
         */
        @NameInMap("Cause")
        public String cause;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Store scheduled power-on and power-off business domain grayscale list\\n</p>
         */
        @NameInMap("Desc")
        public String desc;

        /**
         * <p>The ID of the knowledge.</p>
         * 
         * <strong>example:</strong>
         * <p>-341426256859</p>
         */
        @NameInMap("KnowledgeId")
        public Long knowledgeId;

        /**
         * <p>The owner.</p>
         * 
         * <strong>example:</strong>
         * <p>-mnneiiwtemj-wjuggee</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The name of the owner.</p>
         * 
         * <strong>example:</strong>
         * <p>buc_459782</p>
         */
        @NameInMap("OwnerName")
        public String ownerName;

        /**
         * <p>The Solutions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Type&quot;:&quot;text&quot;,&quot;Value&quot;:&quot;OSS public network access&quot;}</p>
         */
        @NameInMap("Solution")
        public String solution;

        /**
         * <p>The title.</p>
         * 
         * <strong>example:</strong>
         * <p>Makassar International Eight Festival &amp; Forum (F8 Makassar)</p>
         */
        @NameInMap("Title")
        public String title;

        public static ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge build(java.util.Map<String, ?> map) throws Exception {
            ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge self = new ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge();
            return TeaModel.build(map, self);
        }

        public ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge setCause(String cause) {
            this.cause = cause;
            return this;
        }
        public String getCause() {
            return this.cause;
        }

        public ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge setDesc(String desc) {
            this.desc = desc;
            return this;
        }
        public String getDesc() {
            return this.desc;
        }

        public ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge setKnowledgeId(Long knowledgeId) {
            this.knowledgeId = knowledgeId;
            return this;
        }
        public Long getKnowledgeId() {
            return this.knowledgeId;
        }

        public ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge setOwnerName(String ownerName) {
            this.ownerName = ownerName;
            return this;
        }
        public String getOwnerName() {
            return this.ownerName;
        }

        public ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge setSolution(String solution) {
            this.solution = solution;
            return this;
        }
        public String getSolution() {
            return this.solution;
        }

        public ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class ListGovernObjectsResponseBodyPageResultData extends TeaModel {
        /**
         * <p>The time when the report was submitted.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-31 10:10:59</p>
         */
        @NameInMap("CommitTime")
        public String commitTime;

        /**
         * <p>The ID of the governance object.</p>
         * 
         * <strong>example:</strong>
         * <p>139487419630</p>
         */
        @NameInMap("GovernItemId")
        public Long governItemId;

        /**
         * <p>The ID of the governance object.</p>
         * 
         * <strong>example:</strong>
         * <p>-643545112181</p>
         */
        @NameInMap("GovernObjectId")
        public Long governObjectId;

        /**
         * <p>Indicates whether rectification is in progress.</p>
         */
        @NameInMap("IsRectify")
        public Boolean isRectify;

        /**
         * <p>The list of owners.</p>
         */
        @NameInMap("Owners")
        public java.util.List<ListGovernObjectsResponseBodyPageResultDataOwners> owners;

        /**
         * <p>The governance issue object.</p>
         */
        @NameInMap("Problem")
        public ListGovernObjectsResponseBodyPageResultDataProblem problem;

        /**
         * <p>The property values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;status&quot;:&quot;NEW&quot;,&quot;govern_object_id&quot;:&quot;913836&quot;}</p>
         */
        @NameInMap("Properties")
        public java.util.Map<String, ?> properties;

        /**
         * <p>The ID of the rectification.</p>
         * 
         * <strong>example:</strong>
         * <p>-787032739353</p>
         */
        @NameInMap("RectifyId")
        public Long rectifyId;

        /**
         * <p>The name of the rectification.</p>
         * 
         * <strong>example:</strong>
         * <p>Test rectification</p>
         */
        @NameInMap("RectifyName")
        public String rectifyName;

        /**
         * <p>The remediation status.</p>
         * 
         * <strong>example:</strong>
         * <p>NEW</p>
         */
        @NameInMap("RectifyStatus")
        public String rectifyStatus;

        /**
         * <p>The related knowledge base.</p>
         */
        @NameInMap("RelatedKnowledge")
        public java.util.List<ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge> relatedKnowledge;

        /**
         * <p>The status of the governance object.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListGovernObjectsResponseBodyPageResultData build(java.util.Map<String, ?> map) throws Exception {
            ListGovernObjectsResponseBodyPageResultData self = new ListGovernObjectsResponseBodyPageResultData();
            return TeaModel.build(map, self);
        }

        public ListGovernObjectsResponseBodyPageResultData setCommitTime(String commitTime) {
            this.commitTime = commitTime;
            return this;
        }
        public String getCommitTime() {
            return this.commitTime;
        }

        public ListGovernObjectsResponseBodyPageResultData setGovernItemId(Long governItemId) {
            this.governItemId = governItemId;
            return this;
        }
        public Long getGovernItemId() {
            return this.governItemId;
        }

        public ListGovernObjectsResponseBodyPageResultData setGovernObjectId(Long governObjectId) {
            this.governObjectId = governObjectId;
            return this;
        }
        public Long getGovernObjectId() {
            return this.governObjectId;
        }

        public ListGovernObjectsResponseBodyPageResultData setIsRectify(Boolean isRectify) {
            this.isRectify = isRectify;
            return this;
        }
        public Boolean getIsRectify() {
            return this.isRectify;
        }

        public ListGovernObjectsResponseBodyPageResultData setOwners(java.util.List<ListGovernObjectsResponseBodyPageResultDataOwners> owners) {
            this.owners = owners;
            return this;
        }
        public java.util.List<ListGovernObjectsResponseBodyPageResultDataOwners> getOwners() {
            return this.owners;
        }

        public ListGovernObjectsResponseBodyPageResultData setProblem(ListGovernObjectsResponseBodyPageResultDataProblem problem) {
            this.problem = problem;
            return this;
        }
        public ListGovernObjectsResponseBodyPageResultDataProblem getProblem() {
            return this.problem;
        }

        public ListGovernObjectsResponseBodyPageResultData setProperties(java.util.Map<String, ?> properties) {
            this.properties = properties;
            return this;
        }
        public java.util.Map<String, ?> getProperties() {
            return this.properties;
        }

        public ListGovernObjectsResponseBodyPageResultData setRectifyId(Long rectifyId) {
            this.rectifyId = rectifyId;
            return this;
        }
        public Long getRectifyId() {
            return this.rectifyId;
        }

        public ListGovernObjectsResponseBodyPageResultData setRectifyName(String rectifyName) {
            this.rectifyName = rectifyName;
            return this;
        }
        public String getRectifyName() {
            return this.rectifyName;
        }

        public ListGovernObjectsResponseBodyPageResultData setRectifyStatus(String rectifyStatus) {
            this.rectifyStatus = rectifyStatus;
            return this;
        }
        public String getRectifyStatus() {
            return this.rectifyStatus;
        }

        public ListGovernObjectsResponseBodyPageResultData setRelatedKnowledge(java.util.List<ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge> relatedKnowledge) {
            this.relatedKnowledge = relatedKnowledge;
            return this;
        }
        public java.util.List<ListGovernObjectsResponseBodyPageResultDataRelatedKnowledge> getRelatedKnowledge() {
            return this.relatedKnowledge;
        }

        public ListGovernObjectsResponseBodyPageResultData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListGovernObjectsResponseBodyPageResult extends TeaModel {
        /**
         * <p>The paged list of governance objects.</p>
         */
        @NameInMap("Data")
        public java.util.List<ListGovernObjectsResponseBodyPageResultData> data;

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>68</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        public static ListGovernObjectsResponseBodyPageResult build(java.util.Map<String, ?> map) throws Exception {
            ListGovernObjectsResponseBodyPageResult self = new ListGovernObjectsResponseBodyPageResult();
            return TeaModel.build(map, self);
        }

        public ListGovernObjectsResponseBodyPageResult setData(java.util.List<ListGovernObjectsResponseBodyPageResultData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<ListGovernObjectsResponseBodyPageResultData> getData() {
            return this.data;
        }

        public ListGovernObjectsResponseBodyPageResult setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
