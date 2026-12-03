// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class ListSliderCaptchaPagesRequest extends TeaModel {
    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The filter parameters.</p>
     */
    @NameInMap("QueryArgs")
    public ListSliderCaptchaPagesRequestQueryArgs queryArgs;

    public static ListSliderCaptchaPagesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSliderCaptchaPagesRequest self = new ListSliderCaptchaPagesRequest();
        return TeaModel.build(map, self);
    }

    public ListSliderCaptchaPagesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListSliderCaptchaPagesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListSliderCaptchaPagesRequest setQueryArgs(ListSliderCaptchaPagesRequestQueryArgs queryArgs) {
        this.queryArgs = queryArgs;
        return this;
    }
    public ListSliderCaptchaPagesRequestQueryArgs getQueryArgs() {
        return this.queryArgs;
    }

    public static class ListSliderCaptchaPagesRequestQueryArgs extends TeaModel {
        /**
         * <p>The fuzzy name search.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("NameLike")
        public String nameLike;

        public static ListSliderCaptchaPagesRequestQueryArgs build(java.util.Map<String, ?> map) throws Exception {
            ListSliderCaptchaPagesRequestQueryArgs self = new ListSliderCaptchaPagesRequestQueryArgs();
            return TeaModel.build(map, self);
        }

        public ListSliderCaptchaPagesRequestQueryArgs setNameLike(String nameLike) {
            this.nameLike = nameLike;
            return this;
        }
        public String getNameLike() {
            return this.nameLike;
        }

    }

}
