// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeEndUserApplyCoordinateResponseBody extends TeaModel {
    /**
     * <p>The end users of cloud desktops who apply for coordination.</p>
     */
    @NameInMap("DesktopApplyCoordinateModels")
    public java.util.List<DescribeEndUserApplyCoordinateResponseBodyDesktopApplyCoordinateModels> desktopApplyCoordinateModels;

    /**
     * <p>The end users of cloud desktop groups who apply for coordination.</p>
     */
    @NameInMap("DesktopGroupApplyCoordinateModels")
    public java.util.List<DescribeEndUserApplyCoordinateResponseBodyDesktopGroupApplyCoordinateModels> desktopGroupApplyCoordinateModels;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>062B1439-709A-580E-85DF-CE97A1560565</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeEndUserApplyCoordinateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeEndUserApplyCoordinateResponseBody self = new DescribeEndUserApplyCoordinateResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeEndUserApplyCoordinateResponseBody setDesktopApplyCoordinateModels(java.util.List<DescribeEndUserApplyCoordinateResponseBodyDesktopApplyCoordinateModels> desktopApplyCoordinateModels) {
        this.desktopApplyCoordinateModels = desktopApplyCoordinateModels;
        return this;
    }
    public java.util.List<DescribeEndUserApplyCoordinateResponseBodyDesktopApplyCoordinateModels> getDesktopApplyCoordinateModels() {
        return this.desktopApplyCoordinateModels;
    }

    public DescribeEndUserApplyCoordinateResponseBody setDesktopGroupApplyCoordinateModels(java.util.List<DescribeEndUserApplyCoordinateResponseBodyDesktopGroupApplyCoordinateModels> desktopGroupApplyCoordinateModels) {
        this.desktopGroupApplyCoordinateModels = desktopGroupApplyCoordinateModels;
        return this;
    }
    public java.util.List<DescribeEndUserApplyCoordinateResponseBodyDesktopGroupApplyCoordinateModels> getDesktopGroupApplyCoordinateModels() {
        return this.desktopGroupApplyCoordinateModels;
    }

    public DescribeEndUserApplyCoordinateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeEndUserApplyCoordinateResponseBodyDesktopApplyCoordinateModels extends TeaModel {
        /**
         * <p>The time when end users of cloud desktops apply for coordination</p>
         * 
         * <strong>example:</strong>
         * <p>1678794261000</p>
         */
        @NameInMap("ApplyCoordinateTime")
        public Long applyCoordinateTime;

        /**
         * <p>The ID of the cloud desktop.</p>
         * 
         * <strong>example:</strong>
         * <p>ecd-0q4zkk8c4fn2ivvu9</p>
         */
        @NameInMap("DesktopId")
        public String desktopId;

        /**
         * <p>The ID of the end user.</p>
         * 
         * <strong>example:</strong>
         * <p>Alice</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        public static DescribeEndUserApplyCoordinateResponseBodyDesktopApplyCoordinateModels build(java.util.Map<String, ?> map) throws Exception {
            DescribeEndUserApplyCoordinateResponseBodyDesktopApplyCoordinateModels self = new DescribeEndUserApplyCoordinateResponseBodyDesktopApplyCoordinateModels();
            return TeaModel.build(map, self);
        }

        public DescribeEndUserApplyCoordinateResponseBodyDesktopApplyCoordinateModels setApplyCoordinateTime(Long applyCoordinateTime) {
            this.applyCoordinateTime = applyCoordinateTime;
            return this;
        }
        public Long getApplyCoordinateTime() {
            return this.applyCoordinateTime;
        }

        public DescribeEndUserApplyCoordinateResponseBodyDesktopApplyCoordinateModels setDesktopId(String desktopId) {
            this.desktopId = desktopId;
            return this;
        }
        public String getDesktopId() {
            return this.desktopId;
        }

        public DescribeEndUserApplyCoordinateResponseBodyDesktopApplyCoordinateModels setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

    }

    public static class DescribeEndUserApplyCoordinateResponseBodyDesktopGroupApplyCoordinateModels extends TeaModel {
        /**
         * <p>The time when end users of cloud desktop groups apply for coordination</p>
         * 
         * <strong>example:</strong>
         * <p>1678794261000</p>
         */
        @NameInMap("ApplyCoordinateTime")
        public Long applyCoordinateTime;

        /**
         * <p>The ID of the cloud desktop.</p>
         * 
         * <strong>example:</strong>
         * <p>ecd-4gb23xig4bg5smuyd</p>
         */
        @NameInMap("DesktopId")
        public String desktopId;

        /**
         * <p>The ID of the end user.</p>
         * 
         * <strong>example:</strong>
         * <p>Alice</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        public static DescribeEndUserApplyCoordinateResponseBodyDesktopGroupApplyCoordinateModels build(java.util.Map<String, ?> map) throws Exception {
            DescribeEndUserApplyCoordinateResponseBodyDesktopGroupApplyCoordinateModels self = new DescribeEndUserApplyCoordinateResponseBodyDesktopGroupApplyCoordinateModels();
            return TeaModel.build(map, self);
        }

        public DescribeEndUserApplyCoordinateResponseBodyDesktopGroupApplyCoordinateModels setApplyCoordinateTime(Long applyCoordinateTime) {
            this.applyCoordinateTime = applyCoordinateTime;
            return this;
        }
        public Long getApplyCoordinateTime() {
            return this.applyCoordinateTime;
        }

        public DescribeEndUserApplyCoordinateResponseBodyDesktopGroupApplyCoordinateModels setDesktopId(String desktopId) {
            this.desktopId = desktopId;
            return this;
        }
        public String getDesktopId() {
            return this.desktopId;
        }

        public DescribeEndUserApplyCoordinateResponseBodyDesktopGroupApplyCoordinateModels setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

    }

}
