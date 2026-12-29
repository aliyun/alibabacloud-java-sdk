// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaCancelRequest extends TeaModel {
    @NameInMap("hotelBooking")
    public TravelokaCancelRequestHotelBooking hotelBooking;

    public static TravelokaCancelRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaCancelRequest self = new TravelokaCancelRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaCancelRequest setHotelBooking(TravelokaCancelRequestHotelBooking hotelBooking) {
        this.hotelBooking = hotelBooking;
        return this;
    }
    public TravelokaCancelRequestHotelBooking getHotelBooking() {
        return this.hotelBooking;
    }

    public static class TravelokaCancelRequestHotelBooking extends TeaModel {
        @NameInMap("hotelRoomBookingIds")
        public java.util.List<String> hotelRoomBookingIds;

        /**
         * <strong>example:</strong>
         * <p>ON123456</p>
         */
        @NameInMap("issuanceId")
        public String issuanceId;

        /**
         * <strong>example:</strong>
         * <p>U1</p>
         */
        @NameInMap("uniqueId")
        public String uniqueId;

        public static TravelokaCancelRequestHotelBooking build(java.util.Map<String, ?> map) throws Exception {
            TravelokaCancelRequestHotelBooking self = new TravelokaCancelRequestHotelBooking();
            return TeaModel.build(map, self);
        }

        public TravelokaCancelRequestHotelBooking setHotelRoomBookingIds(java.util.List<String> hotelRoomBookingIds) {
            this.hotelRoomBookingIds = hotelRoomBookingIds;
            return this;
        }
        public java.util.List<String> getHotelRoomBookingIds() {
            return this.hotelRoomBookingIds;
        }

        public TravelokaCancelRequestHotelBooking setIssuanceId(String issuanceId) {
            this.issuanceId = issuanceId;
            return this;
        }
        public String getIssuanceId() {
            return this.issuanceId;
        }

        public TravelokaCancelRequestHotelBooking setUniqueId(String uniqueId) {
            this.uniqueId = uniqueId;
            return this;
        }
        public String getUniqueId() {
            return this.uniqueId;
        }

    }

}
