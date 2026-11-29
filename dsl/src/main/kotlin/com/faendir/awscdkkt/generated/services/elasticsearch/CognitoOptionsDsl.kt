@file:Suppress("DEPRECATION")

package com.faendir.awscdkkt.generated.services.elasticsearch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Deprecated
import kotlin.Suppress
import kotlin.Unit
import software.amazon.awscdk.services.elasticsearch.CognitoOptions

@Deprecated(message = "software.amazon.awscdk.services.elasticsearch.CognitoOptions is deprecated in CDK.")
@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildCognitoOptions(initializer: @AwsCdkDsl CognitoOptions.Builder.() -> Unit = {}): CognitoOptions = CognitoOptions.Builder().apply(initializer).build()
