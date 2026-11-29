package com.faendir.awscdkkt.generated.services.sns.subscriptions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sns.subscriptions.EmailSubscription

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildEmailSubscription(emailAddress: String, initializer: @AwsCdkDsl EmailSubscription.Builder.() -> Unit = {}): EmailSubscription = EmailSubscription.Builder.create(emailAddress).apply(initializer).build()
