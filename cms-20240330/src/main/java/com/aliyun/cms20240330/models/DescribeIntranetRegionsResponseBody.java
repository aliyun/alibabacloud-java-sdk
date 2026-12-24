// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeIntranetRegionsResponseBody extends TeaModel {
    /**
     * <p>The result message of the region query.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The list of regions that support internal network probing.</p>
     */
    @NameInMap("regions")
    public java.util.List<DescribeIntranetRegionsResponseBodyRegions> regions;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12A3B4C5-6789-4D0E-9ABC-12DE3F456A7B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the region query is successful. A value of <code>true</code> indicates success, and <code>false</code> indicates failure.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static DescribeIntranetRegionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeIntranetRegionsResponseBody self = new DescribeIntranetRegionsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeIntranetRegionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeIntranetRegionsResponseBody setRegions(java.util.List<DescribeIntranetRegionsResponseBodyRegions> regions) {
        this.regions = regions;
        return this;
    }
    public java.util.List<DescribeIntranetRegionsResponseBodyRegions> getRegions() {
        return this.regions;
    }

    public DescribeIntranetRegionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeIntranetRegionsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeIntranetRegionsResponseBodyRegions extends TeaModel {
        /**
         * <p>The display name of the region, which is the configured Chinese name for the region.</p>
         * 
         * <strong>example:</strong>
         * <p>柔佛州</p>
         */
        @NameInMap("regionCN")
        public String regionCN;

        /**
         * <p>The ID of the region that supports internal network probing.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-southeast-8</p>
         */
        @NameInMap("regionEN")
        public String regionEN;

        public static DescribeIntranetRegionsResponseBodyRegions build(java.util.Map<String, ?> map) throws Exception {
            DescribeIntranetRegionsResponseBodyRegions self = new DescribeIntranetRegionsResponseBodyRegions();
            return TeaModel.build(map, self);
        }

        public DescribeIntranetRegionsResponseBodyRegions setRegionCN(String regionCN) {
            this.regionCN = regionCN;
            return this;
        }
        public String getRegionCN() {
            return this.regionCN;
        }

        public DescribeIntranetRegionsResponseBodyRegions setRegionEN(String regionEN) {
            this.regionEN = regionEN;
            return this;
        }
        public String getRegionEN() {
            return this.regionEN;
        }

    }

}
