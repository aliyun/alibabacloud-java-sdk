// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListSupportedRegionsResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>地域数据集</p>
     */
    @NameInMap("Data")
    public java.util.List<ListSupportedRegionsResponseBodyData> data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static ListSupportedRegionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSupportedRegionsResponseBody self = new ListSupportedRegionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSupportedRegionsResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListSupportedRegionsResponseBody setData(java.util.List<ListSupportedRegionsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListSupportedRegionsResponseBodyData> getData() {
        return this.data;
    }

    public ListSupportedRegionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListSupportedRegionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSupportedRegionsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListSupportedRegionsResponseBodyDataRegionName extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListSupportedRegionsResponseBodyDataRegionName build(java.util.Map<String, ?> map) throws Exception {
            ListSupportedRegionsResponseBodyDataRegionName self = new ListSupportedRegionsResponseBodyDataRegionName();
            return TeaModel.build(map, self);
        }

        public ListSupportedRegionsResponseBodyDataRegionName setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListSupportedRegionsResponseBodyDataRegionName setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListSupportedRegionsResponseBodyData extends TeaModel {
        @NameInMap("RegionCode")
        public String regionCode;

        @NameInMap("RegionName")
        public ListSupportedRegionsResponseBodyDataRegionName regionName;

        public static ListSupportedRegionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListSupportedRegionsResponseBodyData self = new ListSupportedRegionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListSupportedRegionsResponseBodyData setRegionCode(String regionCode) {
            this.regionCode = regionCode;
            return this;
        }
        public String getRegionCode() {
            return this.regionCode;
        }

        public ListSupportedRegionsResponseBodyData setRegionName(ListSupportedRegionsResponseBodyDataRegionName regionName) {
            this.regionName = regionName;
            return this;
        }
        public ListSupportedRegionsResponseBodyDataRegionName getRegionName() {
            return this.regionName;
        }

    }

}
