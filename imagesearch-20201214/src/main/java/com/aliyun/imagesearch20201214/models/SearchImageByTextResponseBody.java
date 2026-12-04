// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imagesearch20201214.models;

import com.aliyun.tea.*;

public class SearchImageByTextResponseBody extends TeaModel {
    /**
     * <p>The authentication details.</p>
     */
    @NameInMap("AccessDeniedDetail")
    public SearchImageByTextResponseBodyAccessDeniedDetail accessDeniedDetail;

    /**
     * <p>The description information of all returned products.</p>
     */
    @NameInMap("Auctions")
    public java.util.List<SearchImageByTextResponseBodyAuctions> auctions;

    /**
     * <p>The error code.</p>
     * <ul>
     * <li>0: Success.</li>
     * <li>Non-zero: Failure.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>The summary of the search results.</p>
     */
    @NameInMap("Head")
    public SearchImageByTextResponseBodyHead head;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Msg")
    public String msg;

    /**
     * <p>All category information.</p>
     */
    @NameInMap("PicInfo")
    public SearchImageByTextResponseBodyPicInfo picInfo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>B3137727-7D6E-488C-BA21-0E034C38A879</p>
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

    public static SearchImageByTextResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SearchImageByTextResponseBody self = new SearchImageByTextResponseBody();
        return TeaModel.build(map, self);
    }

    public SearchImageByTextResponseBody setAccessDeniedDetail(SearchImageByTextResponseBodyAccessDeniedDetail accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public SearchImageByTextResponseBodyAccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public SearchImageByTextResponseBody setAuctions(java.util.List<SearchImageByTextResponseBodyAuctions> auctions) {
        this.auctions = auctions;
        return this;
    }
    public java.util.List<SearchImageByTextResponseBodyAuctions> getAuctions() {
        return this.auctions;
    }

    public SearchImageByTextResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public SearchImageByTextResponseBody setHead(SearchImageByTextResponseBodyHead head) {
        this.head = head;
        return this;
    }
    public SearchImageByTextResponseBodyHead getHead() {
        return this.head;
    }

    public SearchImageByTextResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public SearchImageByTextResponseBody setPicInfo(SearchImageByTextResponseBodyPicInfo picInfo) {
        this.picInfo = picInfo;
        return this;
    }
    public SearchImageByTextResponseBodyPicInfo getPicInfo() {
        return this.picInfo;
    }

    public SearchImageByTextResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SearchImageByTextResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SearchImageByTextResponseBodyAccessDeniedDetail extends TeaModel {
        /**
         * <p>The action of the authentication request.</p>
         * 
         * <strong>example:</strong>
         * <p>imagesearch:SearchImageByText</p>
         */
        @NameInMap("AuthAction")
        public String authAction;

        /**
         * <p>The authentication principal information.</p>
         * 
         * <strong>example:</strong>
         * <p>111</p>
         */
        @NameInMap("AuthPrincipalDisplayName")
        public String authPrincipalDisplayName;

        /**
         * <p>The Alibaba Cloud account ID of the authentication principal.</p>
         * 
         * <strong>example:</strong>
         * <p>222</p>
         */
        @NameInMap("AuthPrincipalOwnerId")
        public String authPrincipalOwnerId;

        /**
         * <p>The type of the authentication principal.</p>
         * 
         * <strong>example:</strong>
         * <p>SubUser</p>
         */
        @NameInMap("AuthPrincipalType")
        public String authPrincipalType;

        /**
         * <p>The encoded full diagnostic message.</p>
         * 
         * <strong>example:</strong>
         * <p>Message</p>
         */
        @NameInMap("EncodedDiagnosticMessage")
        public String encodedDiagnosticMessage;

        /**
         * <p>The type of the no-permission error. Valid values:</p>
         * <ul>
         * <li>ImplicitDeny: No policy is matched.</li>
         * <li>ExplicitDeny: A deny policy is explicitly matched.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ImplicitDeny</p>
         */
        @NameInMap("NoPermissionType")
        public String noPermissionType;

        /**
         * <p>The type of the policy that causes the access denial.</p>
         * 
         * <strong>example:</strong>
         * <p>PauseNotify</p>
         */
        @NameInMap("PolicyType")
        public String policyType;

        public static SearchImageByTextResponseBodyAccessDeniedDetail build(java.util.Map<String, ?> map) throws Exception {
            SearchImageByTextResponseBodyAccessDeniedDetail self = new SearchImageByTextResponseBodyAccessDeniedDetail();
            return TeaModel.build(map, self);
        }

        public SearchImageByTextResponseBodyAccessDeniedDetail setAuthAction(String authAction) {
            this.authAction = authAction;
            return this;
        }
        public String getAuthAction() {
            return this.authAction;
        }

        public SearchImageByTextResponseBodyAccessDeniedDetail setAuthPrincipalDisplayName(String authPrincipalDisplayName) {
            this.authPrincipalDisplayName = authPrincipalDisplayName;
            return this;
        }
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        public SearchImageByTextResponseBodyAccessDeniedDetail setAuthPrincipalOwnerId(String authPrincipalOwnerId) {
            this.authPrincipalOwnerId = authPrincipalOwnerId;
            return this;
        }
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        public SearchImageByTextResponseBodyAccessDeniedDetail setAuthPrincipalType(String authPrincipalType) {
            this.authPrincipalType = authPrincipalType;
            return this;
        }
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        public SearchImageByTextResponseBodyAccessDeniedDetail setEncodedDiagnosticMessage(String encodedDiagnosticMessage) {
            this.encodedDiagnosticMessage = encodedDiagnosticMessage;
            return this;
        }
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        public SearchImageByTextResponseBodyAccessDeniedDetail setNoPermissionType(String noPermissionType) {
            this.noPermissionType = noPermissionType;
            return this;
        }
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        public SearchImageByTextResponseBodyAccessDeniedDetail setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

    }

    public static class SearchImageByTextResponseBodyAuctions extends TeaModel {
        /**
         * <p>The image category.</p>
         * 
         * <strong>example:</strong>
         * <p>8888888</p>
         */
        @NameInMap("CategoryId")
        public Integer categoryId;

        /**
         * <p>The custom content.</p>
         * 
         * <strong>example:</strong>
         * <p>zidingyi</p>
         */
        @NameInMap("CustomContent")
        public String customContent;

        /**
         * <p>The integer attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("IntAttr")
        public Integer intAttr;

        /**
         * <p>The integer attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("IntAttr2")
        public Integer intAttr2;

        /**
         * <p>The integer attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("IntAttr3")
        public Integer intAttr3;

        /**
         * <p>The integer attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("IntAttr4")
        public Integer intAttr4;

        /**
         * <p>The image name.</p>
         * 
         * <strong>example:</strong>
         * <p>2092061_1.jpg</p>
         */
        @NameInMap("PicName")
        public String picName;

        /**
         * <p>The product ID.</p>
         * 
         * <strong>example:</strong>
         * <p>2092061_1</p>
         */
        @NameInMap("ProductId")
        public String productId;

        /**
         * <p>The image similarity score. Valid values: 0 to 1.</p>
         * <blockquote>
         * <p>This field is available only after you upgrade the SDK to V3.1.1.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Score")
        public Float score;

        /**
         * <p>The string attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample attribute value</p>
         */
        @NameInMap("StrAttr")
        public String strAttr;

        /**
         * <p>The string attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample attribute value</p>
         */
        @NameInMap("StrAttr2")
        public String strAttr2;

        /**
         * <p>The string attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample attribute value</p>
         */
        @NameInMap("StrAttr3")
        public String strAttr3;

        /**
         * <p>The string attribute.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample attribute value</p>
         */
        @NameInMap("StrAttr4")
        public String strAttr4;

        public static SearchImageByTextResponseBodyAuctions build(java.util.Map<String, ?> map) throws Exception {
            SearchImageByTextResponseBodyAuctions self = new SearchImageByTextResponseBodyAuctions();
            return TeaModel.build(map, self);
        }

        public SearchImageByTextResponseBodyAuctions setCategoryId(Integer categoryId) {
            this.categoryId = categoryId;
            return this;
        }
        public Integer getCategoryId() {
            return this.categoryId;
        }

        public SearchImageByTextResponseBodyAuctions setCustomContent(String customContent) {
            this.customContent = customContent;
            return this;
        }
        public String getCustomContent() {
            return this.customContent;
        }

        public SearchImageByTextResponseBodyAuctions setIntAttr(Integer intAttr) {
            this.intAttr = intAttr;
            return this;
        }
        public Integer getIntAttr() {
            return this.intAttr;
        }

        public SearchImageByTextResponseBodyAuctions setIntAttr2(Integer intAttr2) {
            this.intAttr2 = intAttr2;
            return this;
        }
        public Integer getIntAttr2() {
            return this.intAttr2;
        }

        public SearchImageByTextResponseBodyAuctions setIntAttr3(Integer intAttr3) {
            this.intAttr3 = intAttr3;
            return this;
        }
        public Integer getIntAttr3() {
            return this.intAttr3;
        }

        public SearchImageByTextResponseBodyAuctions setIntAttr4(Integer intAttr4) {
            this.intAttr4 = intAttr4;
            return this;
        }
        public Integer getIntAttr4() {
            return this.intAttr4;
        }

        public SearchImageByTextResponseBodyAuctions setPicName(String picName) {
            this.picName = picName;
            return this;
        }
        public String getPicName() {
            return this.picName;
        }

        public SearchImageByTextResponseBodyAuctions setProductId(String productId) {
            this.productId = productId;
            return this;
        }
        public String getProductId() {
            return this.productId;
        }

        public SearchImageByTextResponseBodyAuctions setScore(Float score) {
            this.score = score;
            return this;
        }
        public Float getScore() {
            return this.score;
        }

        public SearchImageByTextResponseBodyAuctions setStrAttr(String strAttr) {
            this.strAttr = strAttr;
            return this;
        }
        public String getStrAttr() {
            return this.strAttr;
        }

        public SearchImageByTextResponseBodyAuctions setStrAttr2(String strAttr2) {
            this.strAttr2 = strAttr2;
            return this;
        }
        public String getStrAttr2() {
            return this.strAttr2;
        }

        public SearchImageByTextResponseBodyAuctions setStrAttr3(String strAttr3) {
            this.strAttr3 = strAttr3;
            return this;
        }
        public String getStrAttr3() {
            return this.strAttr3;
        }

        public SearchImageByTextResponseBodyAuctions setStrAttr4(String strAttr4) {
            this.strAttr4 = strAttr4;
            return this;
        }
        public String getStrAttr4() {
            return this.strAttr4;
        }

    }

    public static class SearchImageByTextResponseBodyHead extends TeaModel {
        /**
         * <p>The number of returned results.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("DocsFound")
        public Integer docsFound;

        /**
         * <p>The number of matched results in the instance.</p>
         * <blockquote>
         * <ul>
         * <li><strong>[Deprecated]</strong> This field is deprecated.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("DocsReturn")
        public Integer docsReturn;

        /**
         * <p>The time taken for the search, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        @NameInMap("SearchTime")
        public Integer searchTime;

        public static SearchImageByTextResponseBodyHead build(java.util.Map<String, ?> map) throws Exception {
            SearchImageByTextResponseBodyHead self = new SearchImageByTextResponseBodyHead();
            return TeaModel.build(map, self);
        }

        public SearchImageByTextResponseBodyHead setDocsFound(Integer docsFound) {
            this.docsFound = docsFound;
            return this;
        }
        public Integer getDocsFound() {
            return this.docsFound;
        }

        public SearchImageByTextResponseBodyHead setDocsReturn(Integer docsReturn) {
            this.docsReturn = docsReturn;
            return this;
        }
        public Integer getDocsReturn() {
            return this.docsReturn;
        }

        public SearchImageByTextResponseBodyHead setSearchTime(Integer searchTime) {
            this.searchTime = searchTime;
            return this;
        }
        public Integer getSearchTime() {
            return this.searchTime;
        }

    }

    public static class SearchImageByTextResponseBodyPicInfoAllCategories extends TeaModel {
        /**
         * <p>The category ID.</p>
         * 
         * <strong>example:</strong>
         * <p>88888888</p>
         */
        @NameInMap("Id")
        public Integer id;

        /**
         * <p>The category name.</p>
         * 
         * <strong>example:</strong>
         * <p>other</p>
         */
        @NameInMap("Name")
        public String name;

        public static SearchImageByTextResponseBodyPicInfoAllCategories build(java.util.Map<String, ?> map) throws Exception {
            SearchImageByTextResponseBodyPicInfoAllCategories self = new SearchImageByTextResponseBodyPicInfoAllCategories();
            return TeaModel.build(map, self);
        }

        public SearchImageByTextResponseBodyPicInfoAllCategories setId(Integer id) {
            this.id = id;
            return this;
        }
        public Integer getId() {
            return this.id;
        }

        public SearchImageByTextResponseBodyPicInfoAllCategories setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class SearchImageByTextResponseBodyPicInfo extends TeaModel {
        /**
         * <p>All categories supported by the system.</p>
         */
        @NameInMap("AllCategories")
        public java.util.List<SearchImageByTextResponseBodyPicInfoAllCategories> allCategories;

        public static SearchImageByTextResponseBodyPicInfo build(java.util.Map<String, ?> map) throws Exception {
            SearchImageByTextResponseBodyPicInfo self = new SearchImageByTextResponseBodyPicInfo();
            return TeaModel.build(map, self);
        }

        public SearchImageByTextResponseBodyPicInfo setAllCategories(java.util.List<SearchImageByTextResponseBodyPicInfoAllCategories> allCategories) {
            this.allCategories = allCategories;
            return this;
        }
        public java.util.List<SearchImageByTextResponseBodyPicInfoAllCategories> getAllCategories() {
            return this.allCategories;
        }

    }

}
