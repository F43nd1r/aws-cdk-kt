@file:Suppress("DEPRECATION")

package com.faendir.awscdkkt.generated.services.elasticsearch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Deprecated
import kotlin.Suppress
import kotlin.Unit
import software.amazon.awscdk.services.elasticsearch.EncryptionAtRestOptions

@Deprecated(message = "software.amazon.awscdk.services.elasticsearch.EncryptionAtRestOptions is deprecated in CDK.")
@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildEncryptionAtRestOptions(initializer: @AwsCdkDsl EncryptionAtRestOptions.Builder.() -> Unit = {}): EncryptionAtRestOptions = EncryptionAtRestOptions.Builder().apply(initializer).build()
