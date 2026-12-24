// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListFileCategoriesResponseBody extends TeaModel {
    @NameInMap("FileCategoryList")
    public java.util.List<SddpListFileCategoriesResponseBodyFileCategoryList> fileCategoryList;

    /**
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SddpListFileCategoriesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpListFileCategoriesResponseBody self = new SddpListFileCategoriesResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpListFileCategoriesResponseBody setFileCategoryList(java.util.List<SddpListFileCategoriesResponseBodyFileCategoryList> fileCategoryList) {
        this.fileCategoryList = fileCategoryList;
        return this;
    }
    public java.util.List<SddpListFileCategoriesResponseBodyFileCategoryList> getFileCategoryList() {
        return this.fileCategoryList;
    }

    public SddpListFileCategoriesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SddpListFileCategoriesResponseBodyFileCategoryList extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Code")
        public Long code;

        /**
         * <strong>example:</strong>
         * <p>文档</p>
         */
        @NameInMap("Name")
        public String name;

        public static SddpListFileCategoriesResponseBodyFileCategoryList build(java.util.Map<String, ?> map) throws Exception {
            SddpListFileCategoriesResponseBodyFileCategoryList self = new SddpListFileCategoriesResponseBodyFileCategoryList();
            return TeaModel.build(map, self);
        }

        public SddpListFileCategoriesResponseBodyFileCategoryList setCode(Long code) {
            this.code = code;
            return this;
        }
        public Long getCode() {
            return this.code;
        }

        public SddpListFileCategoriesResponseBodyFileCategoryList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
