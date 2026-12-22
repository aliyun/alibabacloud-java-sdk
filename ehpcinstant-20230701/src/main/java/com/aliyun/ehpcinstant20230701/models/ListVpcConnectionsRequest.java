// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class ListVpcConnectionsRequest extends TeaModel {
    /**
     * <p>The filter conditions for the query.</p>
     */
    @NameInMap("Filter")
    public ListVpcConnectionsRequestFilter filter;

    /**
     * <p>The current page number. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page for a paging query. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static ListVpcConnectionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListVpcConnectionsRequest self = new ListVpcConnectionsRequest();
        return TeaModel.build(map, self);
    }

    public ListVpcConnectionsRequest setFilter(ListVpcConnectionsRequestFilter filter) {
        this.filter = filter;
        return this;
    }
    public ListVpcConnectionsRequestFilter getFilter() {
        return this.filter;
    }

    public ListVpcConnectionsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListVpcConnectionsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public static class ListVpcConnectionsRequestFilter extends TeaModel {
        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-xxx</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static ListVpcConnectionsRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            ListVpcConnectionsRequestFilter self = new ListVpcConnectionsRequestFilter();
            return TeaModel.build(map, self);
        }

        public ListVpcConnectionsRequestFilter setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

}
