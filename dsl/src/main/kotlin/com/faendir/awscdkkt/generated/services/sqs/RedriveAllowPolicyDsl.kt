package com.faendir.awscdkkt.generated.services.sqs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.sqs.RedriveAllowPolicy

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildRedriveAllowPolicy(initializer: @AwsCdkDsl RedriveAllowPolicy.Builder.() -> Unit = {}): RedriveAllowPolicy = RedriveAllowPolicy.Builder().apply(initializer).build()
