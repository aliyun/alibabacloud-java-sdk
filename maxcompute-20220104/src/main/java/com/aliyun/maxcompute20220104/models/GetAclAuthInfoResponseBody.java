// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAclAuthInfoResponseBody extends TeaModel {
    /**
     * <p>The object permission check results and the total number of results.</p>
     */
    @NameInMap("data")
    public GetAclAuthInfoResponseBodyData data;

    /**
     * <p>The request ID, which can be used to locate server-side call logs.</p>
     * 
     * <strong>example:</strong>
     * <p>EFAB5AA9-394A-5B28-81FB-A32F03C4DD13</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetAclAuthInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAclAuthInfoResponseBody self = new GetAclAuthInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAclAuthInfoResponseBody setData(GetAclAuthInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAclAuthInfoResponseBodyData getData() {
        return this.data;
    }

    public GetAclAuthInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAclAuthInfoResponseBodyDataResult extends TeaModel {
        /**
         * <p>The operation to be checked. Valid values: SELECT and DESCRIBE.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT</p>
         */
        @NameInMap("actionType")
        public String actionType;

        /**
         * <p>Indicates whether the caller has the permissions for the specified operation. A value of true indicates that the caller is authorized. A value of false indicates that the caller is not authorized.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isGranted")
        public Boolean isGranted;

        /**
         * <p>The name of the checked object.</p>
         * 
         * <strong>example:</strong>
         * <p>sales_daily</p>
         */
        @NameInMap("objectName")
        public String objectName;

        /**
         * <p>The object type to be checked. Valid values: TABLE, FUNCTION, and RESOURCE.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        @NameInMap("objectType")
        public String objectType;

        public static GetAclAuthInfoResponseBodyDataResult build(java.util.Map<String, ?> map) throws Exception {
            GetAclAuthInfoResponseBodyDataResult self = new GetAclAuthInfoResponseBodyDataResult();
            return TeaModel.build(map, self);
        }

        public GetAclAuthInfoResponseBodyDataResult setActionType(String actionType) {
            this.actionType = actionType;
            return this;
        }
        public String getActionType() {
            return this.actionType;
        }

        public GetAclAuthInfoResponseBodyDataResult setIsGranted(Boolean isGranted) {
            this.isGranted = isGranted;
            return this;
        }
        public Boolean getIsGranted() {
            return this.isGranted;
        }

        public GetAclAuthInfoResponseBodyDataResult setObjectName(String objectName) {
            this.objectName = objectName;
            return this;
        }
        public String getObjectName() {
            return this.objectName;
        }

        public GetAclAuthInfoResponseBodyDataResult setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

    }

    public static class GetAclAuthInfoResponseBodyData extends TeaModel {
        /**
         * <p>The page number of the results, which is fixed to 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The number of objects returned for this permission check.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The list of permission check results for the specified objects.</p>
         */
        @NameInMap("result")
        public java.util.List<GetAclAuthInfoResponseBodyDataResult> result;

        /**
         * <p>The total number of results returned for this permission check.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static GetAclAuthInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAclAuthInfoResponseBodyData self = new GetAclAuthInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAclAuthInfoResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public GetAclAuthInfoResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public GetAclAuthInfoResponseBodyData setResult(java.util.List<GetAclAuthInfoResponseBodyDataResult> result) {
            this.result = result;
            return this;
        }
        public java.util.List<GetAclAuthInfoResponseBodyDataResult> getResult() {
            return this.result;
        }

        public GetAclAuthInfoResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
