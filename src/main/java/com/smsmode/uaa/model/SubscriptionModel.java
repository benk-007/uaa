/**
 * <p>Copyright (C) Calade Technologies, Inc - All Rights Reserved Unauthorized copying of this
 * file, via any medium is strictly prohibited Proprietary and confidential
 */
package com.smsmode.uaa.model;

import com.smsmode.uaa.enumeration.SubscriptionStatusEnum;
import com.smsmode.uaa.model.base.AbstractBaseModel;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * TODO: add your documentation
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 12 Jul 2025</p>
 */
@Entity
@Table(name = "N_SUBSCRIPTION")
@Getter
@Setter
public class SubscriptionModel extends AbstractBaseModel {
    private LocalDate startDate;
    private LocalDate endDate;
    @Enumerated(EnumType.STRING)
    private SubscriptionStatusEnum status;
}
