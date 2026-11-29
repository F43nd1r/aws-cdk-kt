package com.faendir.awscdkkt.generated.services.sns

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.sns.RequestPolicy

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildRequestPolicy(initializer: @AwsCdkDsl RequestPolicy.Builder.() -> Unit = {}): RequestPolicy = RequestPolicy.Builder().apply(initializer).build()
