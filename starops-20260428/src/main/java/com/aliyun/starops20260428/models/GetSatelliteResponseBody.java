// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class GetSatelliteResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The detailed information about the environment agent, including the binding token.</p>
     */
    @NameInMap("satellite")
    public GetSatelliteResponseBodySatellite satellite;

    public static GetSatelliteResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSatelliteResponseBody self = new GetSatelliteResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSatelliteResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSatelliteResponseBody setSatellite(GetSatelliteResponseBodySatellite satellite) {
        this.satellite = satellite;
        return this;
    }
    public GetSatelliteResponseBodySatellite getSatellite() {
        return this.satellite;
    }

    public static class GetSatelliteResponseBodySatellite extends TeaModel {
        /**
         * <p>The creation time. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The description of the environment agent. If not set, this field is an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>Environment agent in the production network</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The ID of the environment agent (Satellite).</p>
         * 
         * <strong>example:</strong>
         * <p>sat-0123456789abcdef</p>
         */
        @NameInMap("satelliteId")
        public String satelliteId;

        /**
         * <p>The name of the environment agent.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-network</p>
         */
        @NameInMap("satelliteName")
        public String satelliteName;

        /**
         * <p>The binding token. The token is in the format of st- followed by 32 lowercase hexadecimal characters. It is used to bind an environment agent to a machine. Anyone with this token can bind a machine to this environment agent, so keep it secure. After a machine is unbound, you can use the same token to bind a new machine.</p>
         * 
         * <strong>example:</strong>
         * <p>st-0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("token")
        public String token;

        /**
         * <p>The last update time. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:00:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        public static GetSatelliteResponseBodySatellite build(java.util.Map<String, ?> map) throws Exception {
            GetSatelliteResponseBodySatellite self = new GetSatelliteResponseBodySatellite();
            return TeaModel.build(map, self);
        }

        public GetSatelliteResponseBodySatellite setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetSatelliteResponseBodySatellite setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetSatelliteResponseBodySatellite setSatelliteId(String satelliteId) {
            this.satelliteId = satelliteId;
            return this;
        }
        public String getSatelliteId() {
            return this.satelliteId;
        }

        public GetSatelliteResponseBodySatellite setSatelliteName(String satelliteName) {
            this.satelliteName = satelliteName;
            return this;
        }
        public String getSatelliteName() {
            return this.satelliteName;
        }

        public GetSatelliteResponseBodySatellite setToken(String token) {
            this.token = token;
            return this;
        }
        public String getToken() {
            return this.token;
        }

        public GetSatelliteResponseBodySatellite setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
