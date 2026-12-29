// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class ListIncidentImpactRegionsResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>影响地域列表</p>
     */
    @NameInMap("Data")
    public java.util.List<ListIncidentImpactRegionsResponseBodyData> data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static ListIncidentImpactRegionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentImpactRegionsResponseBody self = new ListIncidentImpactRegionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIncidentImpactRegionsResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public ListIncidentImpactRegionsResponseBody setData(java.util.List<ListIncidentImpactRegionsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListIncidentImpactRegionsResponseBodyData> getData() {
        return this.data;
    }

    public ListIncidentImpactRegionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListIncidentImpactRegionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIncidentImpactRegionsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListIncidentImpactRegionsResponseBodyDataRegionName extends TeaModel {
        @NameInMap("En")
        public String en;

        @NameInMap("Zh")
        public String zh;

        public static ListIncidentImpactRegionsResponseBodyDataRegionName build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactRegionsResponseBodyDataRegionName self = new ListIncidentImpactRegionsResponseBodyDataRegionName();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactRegionsResponseBodyDataRegionName setEn(String en) {
            this.en = en;
            return this;
        }
        public String getEn() {
            return this.en;
        }

        public ListIncidentImpactRegionsResponseBodyDataRegionName setZh(String zh) {
            this.zh = zh;
            return this;
        }
        public String getZh() {
            return this.zh;
        }

    }

    public static class ListIncidentImpactRegionsResponseBodyData extends TeaModel {
        @NameInMap("RegionCode")
        public String regionCode;

        @NameInMap("RegionName")
        public ListIncidentImpactRegionsResponseBodyDataRegionName regionName;

        public static ListIncidentImpactRegionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListIncidentImpactRegionsResponseBodyData self = new ListIncidentImpactRegionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListIncidentImpactRegionsResponseBodyData setRegionCode(String regionCode) {
            this.regionCode = regionCode;
            return this;
        }
        public String getRegionCode() {
            return this.regionCode;
        }

        public ListIncidentImpactRegionsResponseBodyData setRegionName(ListIncidentImpactRegionsResponseBodyDataRegionName regionName) {
            this.regionName = regionName;
            return this;
        }
        public ListIncidentImpactRegionsResponseBodyDataRegionName getRegionName() {
            return this.regionName;
        }

    }

}
