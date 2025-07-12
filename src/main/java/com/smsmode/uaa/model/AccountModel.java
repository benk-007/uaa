/**
 * <p>Copyright (C) Calade Technologies, Inc - All Rights Reserved Unauthorized copying of this
 * file, via any medium is strictly prohibited Proprietary and confidential
 */
package com.smsmode.uaa.model;

import com.smsmode.uaa.enumeration.AccountTypeEnum;
import com.smsmode.uaa.model.base.AbstractBaseModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * TODO: add your documentation
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 12 Jul 2025</p>
 */
@Entity
@Table(name = "N_ACCOUNT")
@Getter
@Setter
public class AccountModel extends AbstractBaseModel {
    private String name;
    @Enumerated(EnumType.STRING)
    private AccountTypeEnum accountType;
    @OneToOne(cascade = CascadeType.ALL)
    private SubscriptionModel subscription;

}
